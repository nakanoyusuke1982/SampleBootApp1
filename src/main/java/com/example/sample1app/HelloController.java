package com.example.sample1app;
// これは「このクラスがどのグループ（パッケージ）に属しているか」を表します。
// Javaでは、フォルダ構成と一致するようにして「どこに何があるか」を整理します。
import org.springframework.stereotype.Controller;
// Controller というアノテーションを使うために必要です。
// 「外部のライブラリ（Spring）」から機能を読み込む命令です。
import org.springframework.web.bind.annotation.PathVariable;
// PathVariable：URLの中の値を受け取る
import org.springframework.web.bind.annotation.RequestMapping;
// RequestMapping：URLとメソッドを結びつける
import org.springframework.ui.Model;
// Model：HTMLへデータを渡す
import org.springframework.web.servlet.ModelAndView;
// ModelAndView：名前の通り：Model（モデル） → HTMLに渡すデータ View（ビュー） → 表示するテンプレート（HTMLなど）
// この2つを まとめて1つにした便利な入れ物 が ModelAndView です。
import org.springframework.web.bind.annotation.RequestMethod;
// RequestMethod：HTTPリクエストの種類（メソッド）を指定するための列挙型（enum） です。
// Spring Boot では、URLにアクセスされたときに GET なのか POST なのか を区別して処理できます
// 「GET」と「POST」で処理を分けることで、「初期画面表示」と「フォーム送信後の処理」を分けられる。
import org.springframework.web.bind.annotation.RequestParam;

// @RequestParam：HTMLのフォームやURLのパラメータから値を受け取る アノテーションです。

@Controller
public class HelloController {

@RequestMapping(value="/", method=RequestMethod.GET)
public ModelAndView index(ModelAndView mav) {
    mav.setViewName("index");
    mav.addObject("msg", "フォームを送信ください。");
    return mav;
}

@RequestMapping(value="/", method=RequestMethod.POST)
public ModelAndView form(
    @RequestParam(value="check1", required=false) boolean check1,
    @RequestParam(value="radio1", required=false) String radio1,
    @RequestParam(value="select1", required=false) String select1,
    @RequestParam(value="select2", required=false) String[] select2,
    ModelAndView mav) {

    String res = "";
    try {
        res = "check:" + check1 +
              " radio:" + radio1 +
              " select:" + select1 +
              " \nselect2:";
    } catch(NullPointerException e) {}
        try {
            res += select2[0];
            for (int i = 1; i < select2.length; i++) {
                res += ", " + select2[i];
            }
        } catch (NullPointerException e) {
            res += "null";
        }
    
    mav.addObject("msg", res);
    mav.setViewName("index");
    return mav;
}
    }