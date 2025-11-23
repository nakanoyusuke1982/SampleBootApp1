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

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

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
        List<Person> list = null;
        CriteriaBuilder builder = entityManager.getCriteriaBuilder();
        // CriteriaBuilder を取得。 「検索条件を組み立てる工場（Builder）」WHERE句や ORDER BY を作るためのオブジェクト
        CriteriaQuery<Person> query = builder.createQuery(Person.class);
        // CriteriaQuery を作成。　「Person を検索するクエリ（SQLの設計図）」を作る
        Root<Person> root = query.from(Person.class);
        // 検索対象のテーブル（エンティティ）を指定。　
        // FROM Person の意味。　SQLで言うと：「SELECT * FROM people」の people に当たる部分が root（ルート）
        query.select(root).orderBy(builder.asc(root.get("name")));
        // SELECT 句を決める。　「全カラムを取得します」という意味　JPQL で言うと： 「select p from Person p」
        list = (List<Person>)entityManager
            .createQuery(query)
            .getResultList();
        // クエリを実行して結果を取得
        // 実際に DB に問い合わせて、全件取得してリストに入れる
        return list;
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
        CriteriaBuilder builder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Person> query =builder.createQuery(Person.class);
        Root<Person> root = query.from(Person.class);
        query.select(root).where(builder.equal(root.get("name"), fstr));
        List<Person> list = null;
        list = (List<Person>) entityManager.createQuery(query).getResultList();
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


    // 「データベースから指定ページのレコードだけを取り出すメソッド」
    // 1ページ＝2件、page=0 → 最初の2件、page=1 → 次の2件、page=2 → また次の2件
    // というように、ページ番号 × 1ページあたりの件数で DB の取り出し位置を決めている処理
    @Override
    public List<Person> getPage(int page, int limit){
        // メソッドの宣言
        // PersonDAO インターフェースで宣言されている getPage を “実装しています” の意味（@Override）
        // page … 何ページ目か
        // limit … 1ページあたりの表示件数
        // 戻り値は Person のリスト
        int offset = page * limit;
        // offset（取り出しの開始位置）を計算
        // offsetとは？　SQL の OFFSET（何件目から始めるか）に使う
        CriteriaBuilder builder = entityManager.getCriteriaBuilder();
        // CriteriaBuilder を取得
        // CriteriaBuilder とは？　SQL を Java のコードだけで組み立てるための “工場”。　WHERE、ORDER BY などの条件を作るために使う
        CriteriaQuery<Person> query = builder.createQuery(Person.class);
        // CriteriaQuery を作る
        // Person を検索するクエリの「設計図」を作る。SQL で言うと SELECT * FROM people の 骨組みを作る
        Root<Person> root = query.from(Person.class);
        // 検索対象テーブル（FROM句）を指定
        // 「Person テーブルを検索対象にします」という宣言。SQL の FROM people に相当
        query.select(root);
        // SELECT で何を取得するか決める
        // 意味⇒「Person の全カラムを取得します」
        return (List<Person>)entityManager
            .createQuery(query)
            .setFirstResult(offset)
            .setMaxResults(limit)
            .getResultList(); 
            // クエリを実行してページング処理を行う
            // createQuery(query)　⇒　CriteriaQuery をもとに SQL を実際に生成する
            // setFirstResult(offset)　⇒　SQL の OFFSET に相当。取り出し開始位置を指定する
            // setMaxResults(limit)　⇒　1ページあたりに何件取るか（LIMIT）
            // getResultList()　⇒　実際に DB に問い合わせて結果を List<Person> として取得する
    }
}
