import java.util.*;
public class Solution{
  public static class Edge{
    int src, dest;
    public Edge(int s, int d){
      src=s;
      dest=d;
    }
  }
  public static void createGraph(ArrayList<Edge>graph[], int V){
    for(int i=0;i<V;i++)
      graph[i]=new ArrayList<Edge>();
    
    graph[0].add(new Edge(0,2));
    graph[0].add(new Edge(0,3));

    graph[1].add(new Edge(1,0));
    
    graph[2].add(new Edge(2,1));
    
    graph[3].add(new Edge(3,4));
  }
  public static void topSort(ArrayList<Edge> graph[], boolean vis[], int curr, Stack<Integer> st){
    vis[curr]=true;
    for(int i=0;i<graph[curr].size();i++){
      Edge e=graph[curr].get(i);
      if(!vis[e.dest]){
        topSort(graph, vis, e.dest, st);
      }
    }
    st.push(curr);
  }
  public static void dfs(ArrayList<Edge> graph[], int curr, boolean vis[]){
    vis[curr]=true;
    System.out.print(curr+" ");
    
    for(int i=0;i<graph[curr].size();i++){
      Edge e=graph[curr].get(i);
      if(!vis[e.dest]){
        dfs(graph, e.dest, vis);
      }
    }
  }
  
  public static void kosarajuAlgo(ArrayList<Edge> graph[], int V){
    //Step1: build stack of elements based on top sorting
    Stack<Integer>st=new Stack<>();
    boolean vis[]=new boolean[V];
    for(int i=0;i<V;i++){
      if(!vis[i]){
        topSort(graph, vis,i , st);
      }
    }
    //Step2: build a new transposed graph with reversed src and dest connections
    ArrayList<Edge> transpose[]=new ArrayList[V];
    for(int i=0;i<V;i++)
      transpose[i]=new ArrayList<Edge>();
    
    for(int i=0;i<V;i++){
      for(int j=0;j<graph[i].size();j++){
        Edge e=graph[i].get(j);  //e.src -> e.dest
        transpose[e.dest].add(new Edge(e.dest, e.src)); // e.dest -> e.src
      }
    }
    
    //Step3: iterate through transposed graph and stack and print the visited SCC using DFS 
    Arrays.fill(vis, false);
    while(!st.isEmpty()){
      int curr=st.pop();
      if(!vis[curr]){
        dfs(transpose, curr, vis);
        System.out.println();
      }
    }
  }
  public static void main(String args[]){
    int V=5;
    ArrayList<Edge> graph[]=new ArrayList[V];
    createGraph(graph, V);
    kosarajuAlgo(graph, V);
  }
}
