(defn m-parentheses [n]
  (letfn [(f [output open close]
            (if (= close n)
              #{output}
              (into
               (if (< open n) (f (str output "(") (inc open) close) #{})
               (if (< close open) (f (str output ")") open (inc close)) #{}))))]
    (f "" 0 0)))

(= [#{""} #{"()"} #{"()()" "(())"}] (map (fn [n] (m-parentheses n)) [0 1 2]))

(= #{"((()))" "()()()" "()(())" "(())()" "(()())"} (m-parentheses 3))

(= 16796 (count (m-parentheses 10)))

(= (nth (sort (filter #(clojure.string/includes? % "(()()()())") (m-parentheses 9))) 6) "(((()()()())(())))")

(= (nth (sort (m-parentheses 12)) 5000) "(((((()()()()()))))(()))")
