// advent of code 2026: day 01

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

/**
    goal:
        - find the 3 most common ids in a file with numerical ids in each
        - multiply them to obtain result

    - we are counting the freq of each id and taking the top 3 occurrences,
    so thinking hashmap right away, (id -> count)
        - this saves storage as one id is just one key
        - over storing each entry in a data structure that counts each id as a unique
        unit of storage
    - pq to store top 3 ids seen so far using hashmap for the custom comparator

    approach:
    - read the input file line by line, and store the freq of each unique ID in a freq map
    - create a min priority queue that stores top 3 ids so far
        - pq maintains order via a custom comparator that checks the freq of each id in it via
        the freq map
    - iterate over the hashmap ids and add/remove ids from the min pq to maintain
    ids encountered so far with the top 3 freq. at the end of the iteration, we
    will have the global top 3
        - if min pq size is < 3, add current id to pq since we don't have 3 elems
    in it yet so can't do any comparisons
        - if min pq size == 3, that means the pq has top 3 so far
            - if current id's freq > the id with the smallest freq in the top 3 so far
            (top of the min heap), pop the top and add the current id
    - at the end, the pq has the id with the top 3 freq
        - iterate over the pq and multiply the ids in it
        - or keep a running multiplication counter while building pq to avoid having
        to loop over the pq. not a huge cost since its just 3 elems

    - clarifications
        - what if multiple ids have the same freq, bigger id takes precedence if we
        need to pick one? assuming no multiple ids with same freq

    - tc:
        - O(lines) to iterate over each id in file
        - O(nlogk) to iterate over freqMap and add/remove from min pq of size k, n = unique ids, k = 3 for this q
        - final = bounded by O(lines)
    - sc:
        - O(n) for freqMap + O(k) for pq = O(n)

    part 2: product of bottom three instead of top three
 */

class solution {
    public static int process(String inputFile, boolean topThree) throws IOException {
        // read input file and store freq in hashmap, (id -> freq)
        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        String line;
        while((line = br.readLine()) != null) {
            int id = Integer.parseInt(line);
            freqMap.put(id, freqMap.getOrDefault(id, 0) + 1);
        }
    
        // create min pq with custom comparator that orders id's based on their freq in freqMap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a,b) -> 
                topThree ? Integer.compare(freqMap.get(a), freqMap.get(b)) : 
                Integer.compare(freqMap.get(a), freqMap.get(b))
        );

        // iterate over each (id -> freq) in map and maintain top 3 ids encountered so far in pq
        // if id isn't a top 3 right now, it won't be top 3 later, so remove it from candidacy
        for(Map.Entry<Integer, Integer> entry: freqMap.entrySet()) {
            int id = entry.getKey();
            minHeap.add(id);
            if(minHeap.size() > 3)
                minHeap.poll();
        }

        // iterate over pq and multiply the top 3 ids
        int res = 1;
        for(int id: minHeap)
            res *= id;

        return res;
    }

    public static void main(String[] args) {
        try {
            int topThreeIDProduct = process("input.txt", true);
            int bottomThreeIDProduct = process("input.txt", false); 
            System.out.println("part 1: " + topThreeIDProduct);
            System.out.println("part 2: " + bottomThreeIDProduct);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
