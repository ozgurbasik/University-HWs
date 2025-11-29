#lang racket
(define (buildPath rows)
  (cond
    ((null? rows) null)
    (else (cons (car rows)
                (buildPath (cdr rows))))))

(define sample-path (buildPath
  '(("S" "-" "-" "-" "-")
    ("E" "-" "-" "-" "-")
    ("E" "E" "E" "E" "E")
    ("-" "-" "-" "-" "E")
    ("-" "-" "-" "-" "F")
    
   )))


(define (getWidth path)
  (define (column-has-letter? path col)
    (let loop ((rows path))
      (cond
        ((null? rows) #f)
        ((not (equal? (list-ref (car rows) col) "-")) #t)
        (else (loop (cdr rows))))))
  (define (last-non-empty-column path max-col)
    (if (column-has-letter? path max-col)
        max-col
        (last-non-empty-column path (- max-col 1))))
  (if (null? path)
      0
      (+ 1 (last-non-empty-column path (- (length (car path)) 1)))))


(define (getHeight path)
  (define (row-has-letter? row)
    (let loop ((cols row))
      (cond
        ((null? cols) #f)
        ((not (equal? (car cols) "-")) #t)
        (else (loop (cdr cols))))))
  (define (last-non-empty-row path max-row)
    (if (row-has-letter? (list-ref path max-row))
        max-row
        (last-non-empty-row path (- max-row 1))))
  (if (null? path)
      0
      (+ 1 (last-non-empty-row path (- (length path) 1)))))

(define (getLetter path row col)
  (list-ref (list-ref path row) col))

(define (position pred lst)
  (let loop ((lst lst) (index 0))
    (cond
      ((null? lst) #f)
      ((pred (car lst)) index)
      (else (loop (cdr lst) (+ index 1))))))

(define (find-start path)
  (let loop ((rows path) (row 0))
    (if (null? rows)
        #f
        (let ((col (position (lambda (x) (equal? x "S")) (car rows))))
          (if col
              (cons row col)
              (loop (cdr rows) (+ row 1)))))))

(define (find-end path)
  (let loop ((rows path) (row 0))
    (if (null? rows)
        #f
        (let ((col (position (lambda (x) (equal? x "F")) (car rows))))
          (if col
              (cons row col)
              (loop (cdr rows) (+ row 1)))))))

(define (dfs path row col visited)
  (let ((height (getHeight path))
        (width (getWidth path)))
    (cond
      ((or (< row 0) (>= row height) (< col 0) (>= col width)) #f) 
      ((member (cons row col) visited) #f)
      ((equal? (getLetter path row col) "F") '()) 
      ((not (or (equal? (getLetter path row col) "S")
                (equal? (getLetter path row col) "E"))) #f)
      (else
        (let ((visited (cons (cons row col) visited)))
          (or (let ((result (dfs path (+ row 1) col visited))) 
                (if result (cons 'D result) #f))
              (let ((result (dfs path (- row 1) col visited))) 
                (if result (cons 'U result) #f))
              (let ((result (dfs path row (+ col 1) visited)))
                (if result (cons 'R result) #f))
              (let ((result (dfs path row (- col 1) visited))) 
                (if result (cons 'L result) #f))))))))

(define (solvePath path)
  (let ((start (find-start path)))
    (if start
        (dfs path (car start) (cdr start) '())
        #f)))

(display (getHeight sample-path)) ; Should print 5
(newline)
(display (getWidth sample-path))  ; Should print 5
(newline)
(display (getLetter sample-path 0 0)) ; Should print "S"
(newline)
(display (getLetter sample-path 1 0)) ; Should print "E"
(newline)
(display (getLetter sample-path 1 1)) ; Should print "-"
(newline)
(display (getLetter sample-path 4 4)) ; Should print "F"
(newline)
(display (solvePath sample-path)) ; Should print (D D R R R R D D)
(newline)