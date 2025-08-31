package co.com.siigo.crud;

import com.intuit.karate.junit5.Karate;

class RunnerAllTest {

    @Karate.Test
    Karate testCrudAll() {
        return Karate.run("get/fetches-user-list","post/create-user", "put/update-user", "delet/execute-custom-delete-endpoint.feature").relativeTo(getClass());
    }


    @Karate.Test
    Karate testCrudDelet() {
        return Karate.run("delet/execute-custom-delete-endpoint.feature").tags("@eliminarRecurso").relativeTo(getClass());
    }
}