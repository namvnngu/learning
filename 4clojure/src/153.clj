(defn m-pairwise-disjoint-sets? [s]
  (->> (for [x s y s :when (not= x y)] [x y])
       (every? #(= (+ (count (% 0)) (count (% 1)))
                   (count (apply conj (% 0) (% 1)))))))

(= (m-pairwise-disjoint-sets? #{#{\U} #{\s} #{\e \R \E} #{\P \L} #{\.}})
   true)

(= (m-pairwise-disjoint-sets? #{#{:a :b :c :d :e}
                                #{:a :b :c :d}
                                #{:a :b :c}
                                #{:a :b}
                                #{:a}})
   false)

(= (m-pairwise-disjoint-sets? #{#{[1 2 3] [4 5]}
                                #{[1 2] [3 4 5]}
                                #{[1] [2] 3 4 5}
                                #{1 2 [3 4] [5]}})
   true)

(= (m-pairwise-disjoint-sets? #{#{'a 'b}
                                #{'c 'd 'e}
                                #{'f 'g 'h 'i}
                                #{''a ''c ''f}})
   true)

(= (m-pairwise-disjoint-sets? #{#{'(:x :y :z) '(:x :y) '(:z) '()}
                                #{#{:x :y :z} #{:x :y} #{:z} #{}}
                                #{'[:x :y :z] [:x :y] [:z] [] {}}})
   false)

(= (m-pairwise-disjoint-sets? #{#{(= "true") false}
                                #{:yes :no}
                                #{(class 1) 0}
                                #{(symbol "true") 'false}
                                #{(keyword "yes") ::no}
                                #{(class '1) (int \0)}})
   false)

(= (m-pairwise-disjoint-sets? (set [(set [distinct?])
                                    (set [#(-> %) #(-> %)])
                                    (set [#(-> %) #(-> %) #(-> %)])
                                    (set [#(-> %) #(-> %) #(-> %)])]))
   true)

(= (m-pairwise-disjoint-sets? #{#{(#(-> *)) + (quote mapcat) #_nil}
                                #{'+ '* mapcat (comment mapcat)}
                                #{(do) set contains? nil?}
                                #{#_empty?}})
   false)
