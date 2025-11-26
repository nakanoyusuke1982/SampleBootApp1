package com.example.sample1app.repositories;

// Message テーブルに対して、CRUD（検索・保存・削除）を行うための窓口（Repository）コードを書かなくても、JPA が自動でSQLを作ってくれる

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sample1app.Message;

@Repository
// このインターフェースが「データベース操作の役割」を持つことを示す。Spring がコンポーネントとして管理してくれます
public interface MessageRepository
// Class ではなく「interface」なのがポイント
// Repository は「動作の説明」だけ書いて、実装は JPA に任せるため、interfaceで作成します。

    extends JpaRepository<Message, Long> {
        // これは Spring Data JPA の最強機能。　
        // JpaRepository を継承すると、Messageテーブルへの以下の操作がすべて自動で使えるようになります。
        // 自動で使えるメソッド例（書かなくてOK）
        // findAll()
        // findById()
        // save()
        // delete()
        // count()
        // existsById()
        // SQLを書かなくていい！　実装クラスを作らなくていい！
        // <Message, Long> の意味
        // Message	どのエンティティに対するRepositoryか、Long	主キー（id）の型

        public Optional<Message> findById(Long id);
        
    }

