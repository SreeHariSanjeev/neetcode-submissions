class Solution {
    public String foreignDictionary(String[] words) {
      
      Map<Character, Integer> indegree = new HashMap<>();
      Map<Character, ArrayList<Character>> adjacenyMap = new HashMap<>();

        for (String word : words) {
            for (char c : word.toCharArray()) {
                adjacenyMap.putIfAbsent(c, new ArrayList<>());
                indegree.putIfAbsent(c, 0);
            }
        }

      
      String firstWord = words[0];
      for(int i = 1; i<words.length; i++)
      {
            String secondWord = words[i];
            if (firstWord.length() > secondWord.length() &&  firstWord.startsWith(secondWord)) {
                return "";
            }
            char[] diff = findDiff(firstWord, secondWord);
            if(diff.length != 0)
            {
                System.out.println("Diff" +diff);
                char first = diff[0];
                char second = diff[1];
                adjacenyMap.putIfAbsent(first, new ArrayList<>());
                List<Character> ls = adjacenyMap.get(first);
                ls.add(second);
                indegree.put(second, indegree.getOrDefault(second, 0)+1);
            }
            firstWord = secondWord;
      }

    

      Queue<Character> queue = new LinkedList<>();
      for(Map.Entry<Character, Integer> entry : indegree.entrySet() )
      {
        if(entry.getValue() == 0)
        {
            queue.add(entry.getKey());
        }
      }
       System.out.println(queue);
       System.out.println(adjacenyMap);

      List<Character> order = new ArrayList<>();
      while(!queue.isEmpty())
      {
        Character item = queue.poll();
        order.add(item);
        List<Character> adjacents = adjacenyMap.get(item);
        if(adjacents == null)
            continue;
        for(Character ch : adjacents)
        {
            indegree.put(ch, indegree.get(ch)-1);
          
            if(indegree.get(ch) == 0)
            {
                queue.add(ch);
            }
        }
      }
      

      StringBuilder sb = new StringBuilder(order.size());
      for (Character ch : order) {
          sb.append(ch);
       }
       if (order.size() != indegree.size()) {
            return "";
        }
       return sb.toString(); 

    }

    char[] findDiff(String word1, String word2)
    {
        int p1 = 0, p2 = 0;

        while(p1<word1.length() && p2<word2.length())
        {
            char c1 = word1.charAt(p1);
            char c2 = word2.charAt(p2);
            if( c1 != c2)
            {
                return new char[]{c1, c2};
            }
            p1++;
            p2++;
        }
        return new char[0];

    }
}
