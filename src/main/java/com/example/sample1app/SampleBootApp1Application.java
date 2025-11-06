// ➀パッケージとインポート部分

package com.example.sample1app;
// このクラスの住所のようなもの。複数のクラスを整理するために使う

import jakarta.servlet.http.HttpServletRequest;
// ブラウザ（クライアント）から送られてきたHTTPリクエストの情報を扱うクラス
import jakarta.servlet.http.HttpServletResponse;
// ブラウザ（クライアント）にHTTPレスポンスを返すためのクラス

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
// 他のライブラリや部品（Servlet, Spring Bootなど）をこのクラスで使える様にする宣言。


// ➁クラス宣言とアノテーション
@SpringBootApplication
// このクラスがSpring Bootアプリであることを宣言
// 自動設定やコンポーネントスキャンなどを有効化してくれる
@RestController
// このクラスがWebリクエストを受け取り、文字列やデータを返すことを示す。
// HTMLやJSONを返すAPI用のコントローラ
public class SampleBootApp1Application {
	// このクラス自体の名前。Javaではクラス名とファイル名を揃える必要がある
	

// ➂mainメソッド（アプリの入口）
	public static void main(String[] args) {
		// ☆重要☆Javaアプリの実行開始地点。必ず必要なもの。
		// public⇒ Javaが外から呼べるように公開
		// static⇒ クラスをnewせずに実行できる
		// void⇒ 値を返さない
		// main⇒ アプリのスタート地点（特別な名前）
		// String[] args⇒ 実行時に外部から値を受け入れる 
		// イメージはJavaがアプリを実行するとき、まず「mainメソッド」を探して、その中の処理を一番最初に実行する
				
		SpringApplication.run(SampleBootApp1Application.class, args);
		// Spring Bootのアプリを起動する命令。
		// これを呼ぶと、アプリが立ち上がって「http://localhost8080」でアクセスできるようになる。
	}


// ➃RequestMappingメソッド（ルートURLの処理）
@RequestMapping("/test")
// 指定したURL（ここでは /）にアクセスがあった場合に実行されることを示す
public String index(
	// このメソッドが文字列(HTML)を返すことを示す
	HttpServletRequest request,
	HttpServletResponse response) {
	// Webリクエストの情報を受け取ったり（request）、レスポンス（返すデータ）の設定（response）ができるオブジェクト
response.setContentType(MediaType.TEXT_HTML_VALUE);
    //返す内容がHTMLであることをブラウザに伝える 
String content = """
		<html>
			<head>
			<title>Sample App</title>
			</head>
			<body>
			<h1>Sample App</h1>
			<p>This is sample app page!</p>
			</body>
		</html>
		""";
		// """..."""⇒　返すHTMLを文字列として作っている
	return content;
	// ブラウザにHTMLを返す
	}
}