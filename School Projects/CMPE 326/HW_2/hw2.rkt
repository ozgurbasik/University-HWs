#lang racket

;(display "test")

(define (buildPath rows)
  (cond
    ((null? rows) null)
    (else (cons (buildPath (cdr rows))
                  (car rows)))))

(define sample-path (buildPath
'(("S" "-" "-" "-" "-")
("E" "-" "-" "-" "-")
("E" "E" "E" "E" "E")
("-" "-" "-" "-" "E")
("-" "-" "-" "-" "F"))))

;(display sample-path)

(define (getHeight lst)
  (let loop ((lst lst) (count 1))
    (cond
      ((null? lst) count) 
      ((pair? (car lst)) 
       (loop (car lst) (+ count 1)))
      (else 
       (loop (cdr lst) count))))) 

;(displayln (getHeight sample-path))

(define (getWidth lst)
  (let loop ((lst lst) (count -1)) 
    (cond
      ((null? lst) count) 
      (else
       (loop (cdr lst) (+ count 1)))))) 

;(displayln (getWidth sample-path))


(define (getLetter lst row column)
  (let ((row_count 0))
    (cond
      ((= row_count row)
       (list-ref lst (+ column 1))) ;to disclude the lists holding each other at real index 0
      ((< row_count row)
       (getLetter (car lst) (- row 1) column)) ;go 1 row up by going in nested lists
      (else
       (getLetter (cdr lst) row column)))))

(displayln (getLetter sample-path 0 0))

(define (solvePath lst)
  (let ((strat_row 0) (start_column 0) (start "S") (finish "F") (road "E")
                 
                      (cond
                        ((string=? finish (getLetter lst start_row start_column)) ())
                      




        
        

