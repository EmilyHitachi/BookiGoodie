package com.example.demo.book;

import org.springframework.data.jpa.repository.JpaRepository;

interface BookReposity extends JpaRepository<Book, Long> {

}
