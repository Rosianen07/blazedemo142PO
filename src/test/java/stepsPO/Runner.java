package stepsPO;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features =  { "src/test/resources/featuresPO" },    // caminho para suas features
    glue =      { "stepsPO" },                          // caminho para a automação, onde esta a automação
    dryRun = false,                                     // Exibição do log, exibir ou não
    monochrome = true                                   // Detalhes do log
)
public class Runner {
    
}