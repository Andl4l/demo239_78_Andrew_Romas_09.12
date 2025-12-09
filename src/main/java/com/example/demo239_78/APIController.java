package com.example.demo239_78;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


@Controller
@RestController
public class APIController {


    List<Post> posts = new ArrayList<>();



    //1
    //curl -X POST localhost:8080/posts -H "Content-Type: application/json" -d "{ \"title\": \"metel\", \"price\": \"240\", \"author\": \"vladimir\", \"message\": \"horosaya_kniga\"}"
    @PostMapping("/posts")
    public ResponseEntity<Void> addPost2(@RequestBody Post new_post){
        //Post post1 = new_post;
        //post1.setId(posts.size());
        posts.add(new_post);
        return ResponseEntity.ok().build();
    }

    //2
    // curl -X GET localhost:8080/posts
    @GetMapping("/posts")
    public ResponseEntity<List<Post>> getPosts(){
        return ResponseEntity.ok(posts);
    }

    //3
    // curl -X GET localhost:8080/posts/2
    @GetMapping("/posts/{index}")
    public ResponseEntity<Post> getPost_by_ID(@PathVariable("index") Integer id){
        return ResponseEntity.ok(posts.get(id));
    }

    //4
    //curl -X PUT localhost:8080/posts/2 -H "Content-Type: application/json" -d "{ \"title\": \"metel\", \"price\": \"240\", \"author\": \"vladimir\", \"messege\": \"horosaya_kniga\"}"
    @PutMapping("/posts/{index}")
    public ResponseEntity<Void> updatePost_by_ID(@PathVariable("index") Integer id,
                                                 @RequestBody Post new_new_post){
        Post post1 = new_new_post;
        posts.set(id, post1);
        return ResponseEntity.ok().build();
    }

    //5
    // curl -X DELETE localhost:8080/posts/2
    @DeleteMapping("/posts/{index}")
    public ResponseEntity<Void> deletePost_by_ID(@PathVariable("index") Integer id){
        posts.remove(id);
        return ResponseEntity.ok().build();
    }

    //6
    // curl -X DELETE localhost:8080/posts
    @DeleteMapping("/posts")
    public ResponseEntity<Void> delete_all_Posts(@PathVariable("index") Integer id){
        posts.clear();
        return ResponseEntity.ok().build();
    }

    //7
    // curl -X GET localhost:8080/posts/count
    @GetMapping("/posts/count")
    public ResponseEntity<Integer> get_Number_of_Posts(){
        return ResponseEntity.ok(posts.size());
    }


    //8
    // curl -X GET localhost:8080/posts/author/vladimir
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






}
