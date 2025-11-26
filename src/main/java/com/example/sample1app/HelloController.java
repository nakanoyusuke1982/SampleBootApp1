package com.example.sample1app;

// 240～241ページまで
// この HelloController クラスは、Spring Boot の MVCパターン（Model-View-Controller） の中で「Controller（制御）」を担当する部分です。
// つまり、「ブラウザのリクエストを受け取り」「データベースとやり取りし」「HTML画面に結果を渡す」役割を持っています。
// 下記では、クラス全体を6つの機能ごとにわかりやすく説明します

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.sample1app.repositories.PersonRepository;

import ch.qos.logback.core.model.Model;

import com.example.sample1app.Person;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;


@Controller
public class HelloController {

    @Autowired
    PersonRepository repository;
    // @Autowired:PersonRepository
    // （DBとの橋渡し役）を自動で注入する仕組み。つまり、ブラウザで「/」にアクセスするとこのクラスが動き、データベースの内容を取得したり保存したりする。

    @Autowired
    PersonDAOPersonImpl dao;


        @RequestMapping(value = "/find", method=RequestMethod.POST)
        // 「/find に POST（検索ボタン押下）した時に動く処理」
        public ModelAndView search (HttpServletRequest request, ModelAndView mav) {
            // HttpServletRequest request ⇒　画面から送られてきた値（POSTデータ）を受け取るためのオブジェクト
            // ModelAndView mav　⇒　画面に渡すデータ（タイトル・メッセージ・検索結果など）を詰める箱
            mav.setViewName("find");
            // まず最初にビュー名をセット
            // この処理の結果は find.html に返される
            String param = request.getParameter("find_str");
            // 画面から送られた検索文字を取り出す
            // HTMLフォームの <input name="find_str"> に入力された値を取り出す
            if(param == ""){
                mav = new ModelAndView("redirect:/find");
                // 入力が空文字だったらリダイレクト
                // 検索ボックスが空欄なら検索画面に戻す
            } else {
                List<Person> list = dao.find(param);
                mav.addObject("data", list);
            }
            return mav;
        }
        

        @RequestMapping(value = "/find",  method = RequestMethod.GET)
        // このメソッドを どのURL に対して実行するかを指定しています。
        // value = "/find" ブラウザで http://localhost:8080/find にアクセスされたときに呼び出される。
        // method = RequestMethod.GET 「GETリクエスト（＝ページを開くとき）」だけに反応。
        // つまり、find.html のページを最初に表示する処理です。
        public ModelAndView index(ModelAndView mav) {
            // ModelAndView は「画面に渡すデータ(Model)」＋「表示するテンプレート(View)」を一緒に扱うクラスです。
            // Springがこの mav（空のModelAndView）を用意してくれるので、それにデータを詰めて返すことで、HTMLに値を渡せます。
            mav.setViewName("find");
            // 「表示するHTMLテンプレートのファイル名」を指定します。
            // src/main/resources/templates/find.html を表示する、という意味(.htmlは省略して書きます。Thymeleafが自動で探してくれます)
            mav.addObject("msg", "Personのサンプルです。");
            Iterable<Person> list = dao.getAll();
            // dao.getAll() を呼び出して、データベースに登録されている Person の一覧を取得します。
            // dao は PersonDAOPersonImpl で、内部ではこうなっています
            // Query query = entityManager.createQuery("from Person");
            // List<Person> list = query.getResultList();
            // つまり：「Personテーブルにある全データをSELECTしてリストで返す」
            mav.addObject("data", list);
            // 取得した list（Person一覧）を "data" という名前で画面（Thymeleafテンプレート）に渡します。
            // HTML（find.html）ではこう受け取ります👇
            // <tr th:each="item : ${data}">
              // <td th:text="${item.id}"></td>
              // <td th:text="${item.name}"></td>
              // <td th:text="${item.mail}"></td>
              // <td th:text="${item.age}"></td>
           // </tr>
           // ここで ${data} に入っている List<Person> を1件ずつループ表示します。
            return mav;
        }
        


    // 1.一覧ページ（トップページの表示）
        @RequestMapping("/")
        public ModelAndView index(@ModelAttribute("formModel")Person Person, ModelAndView mav) {
            mav.setViewName("index");
            mav.addObject("title", "Hello page");
            mav.addObject("msg", "this is JPA sample data.");
            List<Person> list = dao.getAll();
            mav.addObject("data",list);
            return mav;
        }
        //「/」にアクセスすると、このindex（）メソッドが呼ばれる。
        //repository.findAll()で、Personテーブルの全データを取得
        // それを"data"という名前でHTML(Thymeleafテンプレート)に渡している
        // 最後に"index"というテンプレート(index.html)を表示する 
        
    
    //２.新規登録（POST送信） 
        @RequestMapping(value = "/", method = RequestMethod.POST)
        // このメソッドをHTTPリクエストの「どのURL+メソッド」で呼ぶかを指定する
        // value = "/"⇒トップページ（/）へのアクセス
        // method = RequestMethod.POST⇒フォームの「POST送信」のときだけ実行する
        @Transactional
        // データベースへの変更処理」を「トランザクション」として実行する
        // つまり、保存途中でエラーが出たら全部取り消す（ロールバック）
        // 逆に正常に完了すれば確定（コミット）する
        public ModelAndView form(
            @ModelAttribute("formModel") @Validated Person Person, BindingResult result,ModelAndView mav) {
                // ＨＴＭＬフォームから送られてきた入力値をPersonオブジェクトに自動的に詰める
                // （フォームの<input name= "name">⇒Person#setName()に自動で入る）
                // "formModel"は、Thymeleaf側でth:Object="${formModel}"と対応する
                // （つまりHTMLとJavaを繋ぐ"橋渡し"）
                // @validation⇒送信された値をバリデーション（入力チェック）する。Personクラスに書かれている
                // @NotBlank @Email @Min(0)などのアノテーションを使って、自動的に検証
                // BindingResult result⇒バリデーション効果（エラー情報など）を受け取るためのオブジェクト
                // もし入力にエラーがあればresult.hasErrors()がtureになる
                // ModelAndView mav⇒画面に渡すデータ（Model）+表示するHTML(View)をまとめて扱うためのクラス
                // └SpringがHTMLを描画するときにこのオブジェクトを参照する
                ModelAndView res = null;
                System.out.println(result.getFieldErrors());
                // resは最終的に返すModelAndView
                // System.out.printle(result.getFiledErrors());で、バリデーションエラーをコンソールに出力（デバック用）
                if(!result.hasErrors()){
                    // 入力エラーがない（バリデーションが成功）ときの処理
                    repository.saveAndFlush(Person);
                    // データベースに新しいレコードを保存する
                    // ・save：オブジェクトを保存、flush：即座に反映（トランザクション内で確定）
                    res = new ModelAndView("redirect:/");  
                    // 保存完了後はトップページ（/）にリダイレクト
                    // 「redirect:/」という書き方で、もう一度GET /にアクセスし直す（ブラウザ上では再読み込みの様に見える）
                }else{
                    // else部分（もしエラーがある場合）
                    mav.setViewName("index");
                    // 再びindex.htmlを表示する
                    mav.addObject("title", "Hello page");
                    // HTMLのタイトル部分に渡す
                    mav.addObject("msg", "sorry, error is occurred...");
                    // エラーメッセージを画面に表示
                    Iterable<Person> list = repository.findAll();
                    // DBの全データを再取得し、再描画用に渡す
                    mav.addObject("datalist",list);
                    // index.html側で${datalist}として再表示
                    res = mav;
                }
                return res;
            }
            // フォームからPOST送信された時に呼ばれる
            // 送信されたフォームの入力値（name, mail, age, ect.）が自動的にPersonオブジェクトに入る（@ModelAttributeがその役割）
            // repository.saveAndFlush(Person)で、データベースに保存
            // 保存後はトップページ「/」にリダイレクトして一覧を再表示


    //３.編集画面（GET） 
@RequestMapping(value = "/edit/{id}", method = RequestMethod.GET)
public ModelAndView edit(@ModelAttribute Person Person, @PathVariable Long id, ModelAndView mav) {
    mav.setViewName("edit");
    mav.addObject("title", "edit Person.");
    mav.addObject("msg", "Please edit Person data.");

    Optional<Person> data = repository.findById(id);
     Person result = data.orElse(new Person());
    mav.addObject("formModel", data.get());
    return mav;
}
        // /edit/1のようにアクセスしたとき、{id}の部分が@PathVariable Long idに入る
        // reposotitory.findById(id)で該当するレコードを取得
        // 取得したデータを"formModel"という名前でHTMLに渡す⇒edit.htmlに表示
        // Optional<Person>は「見つかるかもしれない／見つからないかもしれない」という型
        // .orElse(new Person())は「見つからなかった場合は空のPersonを返す」という保険


            // ４．編集（更新）実行（POST）
@RequestMapping(value = "/edit", method = RequestMethod.POST)
@Transactional
public ModelAndView update(@ModelAttribute Person Person, ModelAndView mav) {
    repository.saveAndFlush(Person);
    return new ModelAndView("redirect:/");
}
    // edit.htmlのフォームで変更された内容をPOST送信すると呼ばれる
    // 送信されたPersonをそのままsaveAndFlush()⇒データベース更新
    // 更新が終わったら「/」にリダイレクトして一覧再表示


    // ５.削除画面の表示（GET）
@RequestMapping(value ="delete/{id}", method = RequestMethod.GET)
public ModelAndView delete(@PathVariable int id, ModelAndView mav) {
    mav.setViewName("delete");
    mav.addObject("title","Delete Parson.");
    mav.addObject("msg","Can I delete this record?");
    Optional<Person> data = repository.findById((long)id);
    mav.addObject("formModel",data.get());
    return mav;
}
// /delete/1にアクセスすると、削除確認用ページdelete.htmlを表示
// 該当IDのPerson情報をHTMLに渡して確認用に表示


    // ６.削除実行（POST）
@RequestMapping(value = "delete", method=RequestMethod.POST)
@Transactional
public ModelAndView remove(@RequestParam long id, ModelAndView mav) {
    repository.deleteById(id);
    return new ModelAndView("redirect:/");
}
// delete.htmlのフォームからPOSTを送信されると呼ばれる
// 指定されたidレコードを削除
// 削除後、トップページに戻る


// このメソッドは
// /page/◯ にアクセスした時に
// 「◯ページ目の Person データ」を
// データベースから取り出して
// find.html に表示する
// という ページング（page番号によるデータ分割）用の処理
@RequestMapping(value = "/page/{page}", method = RequestMethod.GET)
// ルーティング設定（リクエストの受付窓口）
// このブラウザが /page/0 や /page/1 などにアクセスするとこのメソッドが実行される
// {page} は URL の一部を変数として受け取れる仕組みです。　例）　/page/3 → page = 3　/page/0 → page = 0
public ModelAndView index(ModelAndView mav, @PathVariable int page) {
    // メソッド宣言
    // ModelAndView mav　⇒　画面に渡すデータ・画面名などを詰める “箱”
    // @PathVariable int page　⇒　/page/{page} の {page} を変数として受け取る。　例）/page/2 → page = 2　/page/0 → page = 0
    mav.setViewName("find");
    // 表示する画面を指定
    // このメソッドの処理が終わったら find.html に画面を表示 する。
    mav.addObject("msg", "Personのサンプルです。");
    // 画面へメッセージを渡す
    // Thymeleaf（find.html）側で ${msg} として表示できる。
    int num = 2;
    // 1ページあたりの表示件数を決める
    // 「1ページに表示する件数は 2 件です」というルール
    Iterable<Person> list = dao.getPage(page, num);
    // DAO（データアクセス）を使ってデータを取得
    // getPage(page, num) の意味
    // page … 何ページ目か（0,1,2…）
    // num … 1ページあたりの件数（ここでは2）
    // DAO 内で offset を計算して DB から必要な件数だけ取り出している
    mav.addObject("data", list);
    // 取得したデータを画面に渡す
    // これにより、find.html で ${data} として検索結果が使えるようになる。
    return mav;
}


}