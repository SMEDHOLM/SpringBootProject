/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package SpringBootProject.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

import SpringBootProject.models.Posts;

public interface PostRepository extends MongoRepository<Posts, String> {
    List<Posts> findTop3ByOrderByIdDesc();

}
