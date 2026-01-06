package com.test03.test03_springboot.controller;

import com.test03.test03_springboot.dto.Board;
import com.test03.test03_springboot.mapper.BoardMapper;
import com.test03.test03_springboot.service.BoardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @GetMapping()
    public ResponseEntity<?> getAll() {
        log.info("[GET] - /boards - 게시글 목록");
        try {
            List<Board> boardList = boardService.list();
            if( boardList == null )
                log.info("조회된 게시글 없음");
            else
                log.info("게시글 수 : " + boardList.size());
                return new ResponseEntity<>(boardList, HttpStatus.OK);
        } catch (Exception e) {
            log.error(null, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{no}")
    public  ResponseEntity<?> getOne(@PathVariable Integer no) {
        log.info("[GET] - /boards/{} - 게시글 조회", no);
        try {
            Board board = boardService.select(no);
            if( board == null ) {
                board = new Board();
                board.setTitle("데이터 없음");
                return new ResponseEntity<>(board, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(board, HttpStatus.OK);
            }
        } catch (Exception e) {
            log.error(null, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping()
    public ResponseEntity<?> create(@RequestBody Board board) {
        log.info("[POST] - /boards - 게시글 등록");
        try {
            int result = boardService.insert(board);
            if( result > 0 )
                return new ResponseEntity<>("게시글 등록 완료", HttpStatus.CREATED);
            else
                return new ResponseEntity<>("게시글 등록 실패", HttpStatus.OK);
        } catch (Exception e) {
            log.error(null, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping()
    public ResponseEntity<?> update(@RequestBody Board board) {
        log.info("[PUT] - /boards - 게시글 수정");
        try {
            int result = boardService.update(board);
            if( result > 0 )
                return new ResponseEntity<>("게시글 수정 완료", HttpStatus.OK);
            else
                return new ResponseEntity<>("게시글 수정 실패", HttpStatus.OK);
        } catch (Exception e) {
            log.error(null, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{no}")
    public ResponseEntity<?> delete(@PathVariable Integer no) {
        log.info("[DELETE] - /boards/{} - 게시글 삭제", no);
        try {
            int result = boardService.delete(no);
            if( result > 0 )
                return new ResponseEntity<>("게시글 삭제 완료", HttpStatus.OK);
            else
                return new ResponseEntity<>("게시글 삭제 실패", HttpStatus.OK);
        } catch (Exception e) {
            log.error(null, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
