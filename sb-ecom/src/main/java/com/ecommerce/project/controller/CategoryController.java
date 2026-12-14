package com.ecommerce.project.controller;

import com.ecommerce.project.model.Category;
import com.ecommerce.project.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired //no need ctor injection
    private CategoryService categoryService;

//    public CategoryController(CategoryService categoryService) {
//        this.categoryService = categoryService;
//    }

    //@GetMapping("/api/public/categories")
    @GetMapping("/public/categories")
//    @RequestMapping(value = "/api/public/categories", method = RequestMethod.GET)
    //@RequestMapping(value = "/public/categories", method = RequestMethod.GET)
//    public List<Category> getAllCategories() {
    public ResponseEntity<List<Category>> getAllCategories() {
//        return categoryService.getAllCategories();
        List<Category> categories = categoryService.getAllCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    //@PostMapping("/api/public/categories")
    @PostMapping("/public/categories")
    //@RequestMapping(value = "/api/public/categories", method = RequestMethod.POST)
    //@RequestMapping(value = "/public/categories", method = RequestMethod.POST)
//    public String createCategory(@RequestBody Category category) {
    public ResponseEntity<String> createCategory(@RequestBody Category category) {

        categoryService.createCategory(category);

        //return "Category added successfully";
        return new ResponseEntity<>("Category added successfully", HttpStatus.CREATED);
    }

    //    @DeleteMapping("/api/admin/categories/{categoryId}")
    @DeleteMapping("/admin/categories/{categoryId}")
//    public String deleteCategory(@PathVariable Long categoryId){
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId) {
        try {
            String status = categoryService.deleteCategory(categoryId);
            //return status;
            //return new ResponseEntity<>(status, HttpStatus.OK);
            //return ResponseEntity.ok(status);
            return ResponseEntity.status(HttpStatus.OK).body(status);
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(e.getReason(), e.getStatusCode());
        }
    }

    //    @PutMapping("/api/public/categories/{categoryId}")
    @PutMapping("/public/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@RequestBody Category category, @PathVariable Long categoryId) {
        try {
            Category savedCategory = categoryService.updateCategory(category, categoryId);
            return new ResponseEntity<>("Category with category id : " + categoryId, HttpStatus.OK);
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(e.getReason(), e.getStatusCode());
        }
    }
}
