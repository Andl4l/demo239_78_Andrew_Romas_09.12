package com.example.demo239_78;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


public class APIController {


    List<Post> posts = new ArrayList<>();


    //1
    // curl -X POST localhost:8080/post/metel/240/vladimir/horosaya_kniga
    @PostMapping("/posts/{title}/{price_index}/{author}/{messege}")
    public ResponseEntity<Void> addPost(@PathVariable  String title,
                                           @PathVariable("price_index") Integer price,
                                           @PathVariable String author,
                                           @PathVariable String messege){
        Post post1 = new Post(title, price, author, messege);
        post1.setId(posts.size());
        posts.add(post1);
        return ResponseEntity.ok().build();
    }

    //1
    // curl -X POST localhost:8080/post -H "Content-Type: application/json" -d '{
    //            "title": "metel",
    //            "price": "240",
    //            "author": "vladimir",
    //            "messege": "horosaya_kniga",
    //          }'
    @PostMapping("/posts")
    public ResponseEntity<Void> addPost2(@RequestBody Post new_post){
        Post post1 = new_post;
        post1.setId(posts.size());
        posts.add(post1);
        return ResponseEntity.ok().build();
    }

    //2
    // curl -X GET localhost:8080/post
    @GetMapping("/posts")
    public ResponseEntity<List<Post>> getPosts(){
        return ResponseEntity.ok(posts);
    }

    //3
    // curl -X GET localhost:8080/post/2
    @GetMapping("/posts/{index}")
    public ResponseEntity<Post> getPost_by_ID(@PathVariable("index") Integer id){
        return ResponseEntity.ok(posts.get(id));
    }

    //4
    // curl -X PUT localhost:8080/post/2/new_metel/250/new_vladimir/new_horosaya_kniga
    @PutMapping("/posts/{index}/{new_title}/{new_price_index}/{new_author}/{new_messege}")
    public ResponseEntity<Void> updatePost_by_ID(@PathVariable("index") Integer id,
                                         @RequestBody String new_title,
                                         @PathVariable("new_price_index") Integer new_price,
                                         @RequestBody String new_author,
                                         @RequestBody String new_messege){
        Post post1 = new Post(new_title, new_price, new_author, new_messege);
        posts.set(id, post1);
        return ResponseEntity.ok().build();
    }

    //5
    // curl -X DELETE localhost:8080/post/2
    @DeleteMapping("/posts/{index}")
    public ResponseEntity<Void> deletePost_by_ID(@PathVariable("index") Integer id){
        posts.remove(id);
        return ResponseEntity.ok().build();
    }

    //6
    // curl -X DELETE localhost:8080/post
    @DeleteMapping("/posts")
    public ResponseEntity<Void> delete_all_Posts(@PathVariable("index") Integer id){
        posts.clear();
        return ResponseEntity.ok().build();
    }

    //7
    // curl -X GET localhost:8080/post/count
    @GetMapping("/posts/count")
    public ResponseEntity<Integer> get_Number_of_Posts(){
        return ResponseEntity.ok(posts.size());
    }


    //8
    // curl -X GET localhost:8080/post/author/vladimir
    @GetMapping("/posts/author/{author}")
    public ResponseEntity<List<Post>> get_Number_of_Posts(@RequestBody String author){
        LinkedList<Post> authors_posts= new LinkedList<>();
        for (int i = 0; i < posts.size(); i++) {
            if(posts.get(i).getAuthor() == author){
                authors_posts.add(posts.get(i));
            }
        }
        return ResponseEntity.ok(authors_posts);
    }

    //на пятерку

    //9
    // curl -X GET localhost:8080/post/author/vladimir
    @GetMapping("/posts/author/{author}")
    public ResponseEntity<List<Post>> last_20(@RequestBody String author){
        LinkedList<Post> authors_posts= new LinkedList<>();
        for (int i = 0; i < posts.size(); i++) {
            if(posts.get(i).getAuthor() == author){
                authors_posts.add(posts.get(i));
            }
        }
        return ResponseEntity.ok(authors_posts);
    }




}
