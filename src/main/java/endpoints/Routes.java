package endpoints;

public class Routes {

    private static final String BASE = "/api/collections/demo-collection/records";

    public static String getUsers() {
        return BASE;
    }

    public static String createUser(int projectId) {
        return BASE + "?project_id=" + projectId;
    }

    public static String deleteUser(String id, int projectId) {
        return BASE + "/" + id + "?project_id=" + projectId;
    }

    public static String updateUser(String id, int projectId) {
        return BASE + "/" + id + "?project_id=" + projectId;
    }

    public static String patchUser(String id, int projectId) {
        return BASE + "/" + id + "?project_id=" + projectId;
    }



}
