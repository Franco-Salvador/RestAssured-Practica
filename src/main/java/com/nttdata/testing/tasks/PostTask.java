package com.nttdata.testing.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import io.restassured.http.ContentType;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PostTask implements Task {

    private final String title;

    public PostTask(String title) {
        this.title = title;
    }

    public static PostTask withTitle(String title) {
        return instrumented(PostTask.class, title);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Post.to("/tasks")
                .with(request -> request.contentType(ContentType.JSON)
                        .body("{\"title\":\"" + title + "\"}")
                        .log().all()));
    }
}
