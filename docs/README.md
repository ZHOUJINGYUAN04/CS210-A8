# A8 DIY SpellChecker

Each student should complete this README individually, even when pair programming.

## Basic Information

Your name: Zhou Jingyuan

Programming partner name, if any:

Other collaborators, including TAs:

If anyone was particularly helpful, please give them a shout-out here:

## References

Any references or resources used besides JavaDoc and course materials:

If you used generative AI, how did you use it? What role did it play in your learning?

## Assignment Reflection

Please reflect on your experience with this assignment. Include:

- the benchmark output `Timer.java` reported when benchmarking the `ArrayList`-backed dictionary against the `HashSet`-backed dictionary
- what you observed in that benchmark
- which data structures you chose for the dictionary and near-miss suggestions, and why
- any other important design choices you made
- what was most challenging or most interesting about the assignment?

I observed that from 'Timer' output is that when the word count increase dramatically, ListDictionary got much slower than HashSetDictionary, so that the ArrayList dictionary need longer time complexity than the HashSet. 

This observation convinced that the data structure choice of HashSet for dictionary make sense because it much faster. 

For this assignment, the most challenging part is getting all the edge cases right for near-miss generation. 

