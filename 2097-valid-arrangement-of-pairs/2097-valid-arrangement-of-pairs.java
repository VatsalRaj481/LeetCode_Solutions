class Solution {
    public int[][] validArrangement(int[][] pairs) {
       Map<Integer,Deque<Integer>> graph = new HashMap<>();
       Map<Integer,Integer> inDegree = new HashMap<>();
       Map<Integer,Integer> outDegree = new HashMap<>();
       for(int[] pair:pairs){
        int u=pair[0], v=pair[1];
        graph.computeIfAbsent(u,k->new ArrayDeque<>()).addLast(v);
        inDegree.put(v,inDegree.getOrDefault(v,0)+1);
        outDegree.put(u,outDegree.getOrDefault(u,0)+1);
       }

       int start = pairs[0][0];
       for(int node:graph.keySet()){
        int out = outDegree.getOrDefault(node,0);
        int in = inDegree.getOrDefault(node,0);
        if(out-in==1){
            start=node;
            break;
        }
       }

       //Heirholzer's Algorithm to find an euclidean path
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);
        while(!stack.isEmpty()){
            int node=stack.peek();
            if(graph.containsKey(node) && !graph.get(node).isEmpty()){
                int next = graph.get(node).removeLast();
                stack.push(next);
            }
            else{
                path.add(stack.pop());
            }
        }
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];
        for(int i=0;i<pairs.length;i++){
            result[i][0]=path.get(i);
            result[i][1]=path.get(i+1);
        }
        return result;
    }
}