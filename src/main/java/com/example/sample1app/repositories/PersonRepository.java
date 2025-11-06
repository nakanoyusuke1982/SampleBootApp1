package com.example.sample1app.repositories;
// Javaでは同じプロジェクト内でも機能ごとにフォルダを分けるのが一般的
// repositoriesは「リポジトリ層」（データアクセス層）をまとめる場所

import org.springframework.data.jpa.repository.JpaRepository;
// JpaRepositoryはSpring Data JPAが提供するインターフェースのこと
// これを継承する事で、下記のような便利なメソッドを「自動で」使える様になる
// findAll()　全件取得
// findById() IDで検索
// save(entity) 新規登録・更新
// deleteById(id) 削除

import org.springframework.stereotype.Repository;
// @Repositoryは「このクラスはデータアクセス層です」とSpringに教えるアノテーション
// これを付けることで、Springがこのクラスを自動的に認識・管理してくれる（＝DIコンテナに登録）

import com.example.sample1app.Person;
// このリポジトリが操作するエンティティ（テーブルに対応するクラス）がPersonである事を示す。

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    // ここが一番大事な部分！！
    // Person...操作対象のエンティティクラス（例：Personテーブル）
    // Long...主キー（id）の型
    // を指定している。つまり「PersonテーブルのレコードをLong型のIDで管理するリポジトリ」です。
    // JpaRepositoryを継承することでSQLを書かずにデータベース操作が可能になる。
    // PersonRepositoryというのは、Sprring Data JPA（データアクセス層）の仕組みを使って、データベースの操作（CRUD）を自動で行えるようにするクラス
}
