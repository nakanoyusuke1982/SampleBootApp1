package com.example.sample1app;

import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.example.sample1app.repositories.MessageRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

// 全体像（まずは役割の全体理解）
// この Controller は2つの処理を担当しています。
// ➀ GET /msg/　→ メッセージ一覧画面を表示
// （フォーム + メッセージ一覧）
// ➁ POST /msg/→ 新しいメッセージを保存して一覧に戻る

@Controller
@RequestMapping("/msg")
public class MessageController {
    // このクラスが Webリクエストを処理するクラス であることを示す。
    // @RequestMapping("/msg")　このクラスの中のすべてのURLの頭に「/msg」 が付く。
    @Autowired
    PersonDAOMessageImpl dao;

    @Autowired
    MessageRepository repository;
    // MessageRepository を自動で注入　→ DBアクセスができるようになる。

    @PersistenceContext
    EntityManager entityManager;
    // EntityManager を注入→ JPA の低レベル操作ができる（今回は使っていない）

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public ModelAndView index(ModelAndView mav,
            @ModelAttribute("formModel") Message message) {

        mav.setViewName("messages/index");
        mav.addObject("title", "Message");
        mav.addObject("msg", "Messageのサンプルです。");
        mav.addObject("formModel", message);
        List<Message> list = dao.getAll();
        mav.addObject("data", list);
        return mav;
    }

    @RequestMapping(value = "/", method = RequestMethod.POST)
    @Transactional
    public ModelAndView msgform(ModelAndView mav,
            @ModelAttribute("formModel") Message message) {
    // POSTハンドラー（メッセージ保存）
    // フォーム送信後の処理
    
        mav.setViewName("showMessage");
        message.setDatetime(Calendar.getInstance().getTime());
        // Message の datetime フィールドに「現在の日時」を入れる。
        repository.saveAndFlush(message);
        // 新しい Message を DB に保存。Person ID が入っていれば自動で Person に紐づく（JPA が person_id をセットする）

        mav.addObject("title", "Message");
        mav.addObject("msg", "新しいMessageを受け付けました。");

        return new ModelAndView("redirect:/msg/");
    }
}
