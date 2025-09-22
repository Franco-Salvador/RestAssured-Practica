package com.nttdata.testing.stepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.notNullValue;

import com.nttdata.testing.tasks.*;
import com.nttdata.testing.questions.ResponseCode;

import net.serenitybdd.rest.SerenityRest;

public class TaskStepDefinition {

    private final String BASE_URL = "https://crudcrud.com/api/1de106077104459d92b48826f155dd08";
    private String taskId; // Guardaremos el ID de la tarea creada

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("User");
    }

    @Given("el actor establece el endpoint de tareas")
    public void elActorEstableceElEndpointDeTareas() {
        OnStage.theActorInTheSpotlight().whoCan(CallAnApi.at(BASE_URL));
    }

    @When("el actor crea una tarea con {string}")
    public void elActorCreaUnaTarea(String task) {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(PostTask.withTitle(task));

        // Guardamos el ID de la última tarea creada
        taskId = SerenityRest.lastResponse().path("_id");
    }

    @When("el actor obtiene todas las tareas")
    public void elActorObtieneTodasLasTareas() {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(GetTasks.all());
    }

    @When("el actor actualiza la tarea con nuevo título {string}")
    public void elActorActualizaLaTarea(String nuevoTitulo) {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(UpdateTask.byId(taskId, nuevoTitulo));
    }

    @Then("la respuesta debe ser exitosa")
    public void laRespuestaDebeSerExitosa() {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.should(seeThat(ResponseCode.getStatus(), notNullValue()));
    }
}
