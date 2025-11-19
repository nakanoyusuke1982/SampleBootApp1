package com.example.sample1app;

// このコードはPersonDAO<Person>インターフェースを実際に動かせる形に実装したクラス
// つまり、「Person（人）テーブルの全データをデータベースから取得する処理」を実際に行うクラス（DAOの実装）
// このクラスの役割は…「Personテーブルの全件データを取得して返す、データアクセス専用クラス（DAOの実装）」です。

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

import org.hibernate.annotations.processing.SQL;
import org.springframework.stereotype.Repository;

@Repository
// このクラスが「データベースアクセス専用クラス」であることをSpringに知らせるアノテーション。
// Springが自動的にこのクラスをスキャンして、DI（依存性注入）できるようにします。
// implements PersonDAO<Person>　「PersonDAO インターフェースのルールに従って動くクラスです」という宣言。
// つまり、getAll() メソッドを必ず実装しなければなりません。
public class PersonDAOPersonImpl implements PersonDAO<Person> {
    private static final long serialVersionUID = 1L;

    @PersistenceContext
    private EntityManager entityManager;
    // EntityManager は JPA（Java Persistence API）の「データベース操作を行うオブジェクト」です。
    // データの検索、登録、更新、削除などを行う「窓口」です。
    // @PersistenceContext
    // Springが自動的に EntityManager を注入（インジェクション）してくれます。つまり、手動でnewしなくてもOK。
    public PersonDAOPersonImpl(){
        super();
        // 親クラスのコンストラクタ（super()）を呼び出すだけの空のコンストラクタです。
        // Springがこのクラスをインスタンス化する際に必要になるため定義されています。（なくても自動的に生成されますが、明示的に書く場合もあります）
    }

    @Override
    public List<Person> getAll() {
        Query query = entityManager.createQuery("from Person");
        // Query query = entityManager.createQuery("from Person");
        // JPQL（Java Persistence Query Language）を使ってクエリを作成。
        // "from Person" は SQL の SELECT * FROM person に相当します。
        // Person は Java のエンティティクラス（@Entity で定義されているクラス）です。
        @SuppressWarnings("unchecked")
        // query.getResultList() が「型安全ではない」と警告されるため、それを無視する指示です。（Javaのジェネリクスの仕様によるものです）
        List<Person> list = query.getResultList();
        // クエリを実行して、結果を List<Person> 型で取得します。
        // Listの中には、DBテーブル「people（Personに対応する）」の全レコードが入ります。
        entityManager.close();
        // EntityManagerを閉じる処理。
        return list;
        // DBから取得した全レコードを返します。コントローラなどで受け取って、画面表示に使うことができます。

    }

    // ★★★ findById の実装 追加 ★★★
    // このコードは「JPA(Entity Manager)を使って、Personテーブルからデータを検索する処理」を実装している
    // 全体像
    // あなたが書いているのは、DAO（データアクセスオブジェクト） の実装です。
    // findById(long id) … ID（主キー）で１件の Person を検索
    // findByName(String name) … 名前で複数の Person を検索
    // どちらも EntityManager を使ってデータベース検索を実行しています。
    @Override
    // @Override 親インターフェース（PersonDAO）で定義されたfindById を “実際に実装しています” という宣言。
    public Person findById(long id) {
        // 引数：long id → 検索したい ID　戻り値：Person → ID に一致した Person オブジェクト1件
        return (Person)entityManager.createQuery("from Person where id = "+ id).getSingleResult();
        // JPQL（Java の DB 用クエリ言語）で検索する準備
        // "from Person" は SQL の SELECT * FROM people に相当
        // where id = 1 のように条件を付けて 1件を特定
        
        // .getSingleResult()「検索結果が1件だけ返ってくる」ことを期待するメソッド
        // 1件見つかったら Person が返る  0件 or 2件以上見つかった場合は 例外が出る

        // findById このメソッドは、
        // ✔ id を受け取り
        // ✔ Person テーブルから
        // ✔ ID が一致する1件だけを取得
        // ✔ Person として返す  という処理
    }

    // ★★★ findByName の実装 追加 ★★★
    @SuppressWarnings("unchecked")
    // createQuery() の結果が型推論できず「型が安全ではありません」という警告が出るのでそれを消すための記述
    @Override
    public List<Person> findByName(String name) {
        // 引数：name → 検索したい名前
        //戻り値：List<Person> → 名前に一致した複数件の Person を返せるようにしている
        return (List<Person>)entityManager.createQuery("from Person where name = '" + name + "'").getResultList();
    }

    @Override
    public List<Person> find(String fstr){
        // fstr → 画面から入力された検索文字（ID かもしれないし、名前かもしれないし、メールの一部かもしれない）
        // 例）fstrは検索文字（例：山田、taro、10など）
        // List<Person> → 検索結果を複数件返す

        // DAO（データアクセサ）クラスのメソッド
        // 検索文字 fstr を受け取る
        // 検索結果として List<Person> を返す
        List<Person> list = null;
        // 検索結果を格納するリスト
            Query query = entityManager
                .createNamedQuery("findWithName")
                // 名前検索クエリを呼び出す
                // NamedQuery「findWithName」を実行
                .setParameter("fname", "%" + fstr + "%");
                // Like検索用に値をセット
                // これは SQL の LIKE 用キーワード　例：fstr = "田" → "%田%"
            list = query.getResultList();
            return list;
    }
    
    @SuppressWarnings("unchecked")
    @Override
    public List<Person> findByAge(int min, int max) {
        return (List<Person>)entityManager
            .createNamedQuery("findByAge")
            .setParameter("min", min)
            .setParameter("max", max)
            .getResultList(); 
    }

}
