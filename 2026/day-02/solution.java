// advent of code 2026: day 02

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

/**
    - roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv.......
    - color coordinates appear in repeating r o y g b v pattern, its infinite 
    - we are given the next color to go to from the current step as input obvgr..
        - always start at r
        - so in this ex, start at r and go to o with 1 step, then go from o to b with 3 steps
    - goal: tally the total distance traveled(steps) upon visiting all coordinates given by input

    - since the pattern is repeating, the coordinates are in a circular structure, this is the
    key for this problem 
    pos: 1 2 3 4 5 6
    clr: r o y g b v
         
        -->  r  --    
      /   /    \   \   
      ^  v      o   v   can only move this direction 
      |  |      |   | 
         b      y   v
       ^  \    /   /
        \__  g <--

    - traveling frontwards is just position of target - position of curr
        - dist(o to v) = 6 - 2 = 4
    - traveling "backwards" 
        - dist(v to o) = 2 - 6 = -4
        - if dist is negative, that means we travel that many steps to reach the target
        if we were to look back and go to the target.. but we can't go back, we have to
        go forward in the circular structure
            - this also means we have to travel that many steps from target to curr
            - if it takes 4 steps to go from target to curr, it must take 6(total steps) - 4 steps to
            go to from curr back to target since its a circular structure and there are 6 steps total    
*/

class solution {
    public static int process(String inputFile) throws IOException {
        HashMap<Character, Integer> positionMap = new HashMap<>();
        positionMap.put('r', 1);
        positionMap.put('o', 2);
        positionMap.put('y', 3);
        positionMap.put('g', 4);
        positionMap.put('b', 5);
        positionMap.put('v', 6);

        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        String command = br.readLine();
        Character currColour = 'r';
        int totalDistance = 0;
        for(int i=0; i<command.length(); i++) {
            Character targetColour = command.charAt(i);
            int currPos = positionMap.get(currColour);
            int targetPos = positionMap.get(targetColour);

            int distance = targetPos - currPos;
            // going backwards case
            if(distance <= 0)
                distance = 6 + distance;

            totalDistance += distance;
            currColour = targetColour;
        }

        return totalDistance;
    }

    public static void main(String[] args) {
        try {
            int res = process("input.txt");
            System.out.println(res);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
