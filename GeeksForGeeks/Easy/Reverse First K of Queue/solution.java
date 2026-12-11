class Solution {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        Stack<Integer>st=new Stack<>();
        if(k < 0 || k > q.size()) return q;
        //stack me daloo k element
        for(int i=0;i<k;i++)st.push(q.poll());
    
        // phir se queue me daloo stack se
        while(!st.isEmpty()){
            q.add(st.pop());
        }
        int n=q.size()-k;
        
        //aage se nikloo pichee dalooo
        for(int i=0;i<n;i++) q.add(q.poll());
        return q;
        
    }
}