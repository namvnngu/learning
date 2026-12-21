(defn m-balance-bracket? [s]
  (let [m {\} \{ \] \[ \) \(}]
    (loop [v (first s)
           r (rest s)
           st []]
      (if (nil? v)
        (empty? st)
        (case v
          (\{ \[ \() (recur (first r) (rest r) (conj st v))
          (\} \] \)) (if (= (m v) (last st)) (recur (first r) (rest r) (pop st)) false)
          (recur (first r) (rest r) st))))))

(m-balance-bracket? "This string has no brackets.")

(m-balance-bracket? "class Test {
                          public static void main(String[] args) {
                            System.out.println(\"Hello world.\");
                          }
                        }")

(not (m-balance-bracket? "(start, end]"))

(not (m-balance-bracket? "())"))

(not (m-balance-bracket? "[ { ] } "))

(m-balance-bracket? "([]([(()){()}(()(()))(([[]]({}()))())]((((()()))))))")

(not (m-balance-bracket? "([]([(()){()}(()(()))(([[]]({}([)))())]((((()()))))))"))

(not (m-balance-bracket? "["))
