(defn m-index-seq [coll]
  (reduce
   #(conj %1 (vector %2 (count %1)))
   []
   coll))

(= (m-index-seq [:a :b :c]) [[:a 0] [:b 1] [:c 2]])

(= (m-index-seq [0 1 3]) '((0 0) (1 1) (3 2)))

(= (m-index-seq [[:foo] {:bar :baz}]) [[[:foo] 0] [{:bar :baz} 1]])
