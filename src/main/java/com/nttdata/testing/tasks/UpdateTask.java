package com.nttdata.testing.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;
import io.restassured.http.ContentType;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class UpdateTask implements Task {

    private final String id, newTitle;

    public UpdateTask(String id, String newTitle) {
        this.id = id;
        this.newTitle = newTitle;
    }

    public static UpdateTask byId(String id, String newTitle) {
        return instrumented(UpdateTask.class, id, newTitle);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Put.to("/tasks/" + id)
                .with(request -> request.contentType(ContentType.JSON)
                        .body("{\"title\":\"" + newTitle + "\"}")
                        .log().all()));
    }
}
