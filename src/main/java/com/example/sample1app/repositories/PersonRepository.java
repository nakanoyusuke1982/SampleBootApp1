package com.example.sample1app.repositories;
// Javaでは同じプロジェクト内でも機能ごとにフォルダを分けるのが一般的
// repositoriesは「リポジトリ層」（データアクセス層）をまとめる場所
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.sample1app.Person;
import org.springframework.data.repository.query.Param;



@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    // ここが一番大事な部分！！
    // Person...操作対象のエンティティクラス（例：Personテーブル）
    // Long...主キー（id）の型
    // を指定している。つまり「PersonテーブルのレコードをLong型のIDで管理するリポジトリ」です。
    // JpaRepositoryを継承することでSQLを書かずにデータベース操作が可能になる。
    // PersonRepositoryというのは、Sprring Data JPA（データアクセス層）の仕組みを使って、データベースの操作（CRUD）を自動で行えるようにするクラス
    @Query("SELECT d FROM Person d ORDER BY d.name")
    List<Person> findAllOrderByName ();
      
    public Optional<Person> findById(Long name);
      public List<Person> findByNameLike(String name);
      public List<Person> findByIdNotNullOrderByIdDesc();
      public List<Person> findByAgeGreaterThan(Integer age);
      public List<Person> findByAgeBetween(Integer age1, Integer age2);

    @Query("from Person where age > :min and age < :max")
    public List<Person> findByAge(@Param("min") int min, @Param("max") int max);
    }

