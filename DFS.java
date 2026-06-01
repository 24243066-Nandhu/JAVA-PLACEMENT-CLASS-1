import java.util.*;

public class DFS {

    static boolean dfs(
            String city,
            String destination,
            Map<String, List<String>> graph,
            Set<String> visited,
            List<String> path) {

        visited.add(city);
        path.add(city);

        if(city.equals(destination))
            return true;

        for(String neighbour : graph.get(city)) {

            if(!visited.contains(neighbour)) {

                if(dfs(neighbour,destination,graph,visited,path))
                    return true;
            }
        }

        path.remove(path.size() - 1);
        return false;
    }

    public static void main(String[] args) {

        Map<String,List<String>> graph =
                new HashMap<>();

        graph.put("Chennai",
                Arrays.asList(
                        "Vellore",
                        "Kanchipuram"));

        graph.put("Vellore",
                Arrays.asList("Salem"));

        graph.put("Kanchipuram",
                Arrays.asList("Salem"));

        graph.put("Salem",
                new ArrayList<>());

        List<String> path =
                new ArrayList<>();

        dfs("Chennai",
            "Salem",
            graph,
            new HashSet<>(),
            path);

        System.out.println(
            "Route : "
            + String.join(" -> ", path));

        System.out.println(
            "Roads : "
            + (path.size() - 1));
    }
}