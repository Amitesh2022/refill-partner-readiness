package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Orchard café partnership","Outreach team","Café","Invited","REFILL-17",LocalDate.now().plusDays(2),"Check weekday opening hours with the venue manager.",4));
  repo.insert("2",new DeskRecord.Input("Canal community venue","Neighbourhood desk","Community venue","Checking","REFILL-18",LocalDate.now().plusDays(6),"Confirm which entrance visitors can use without a step.",5));
  repo.insert("3",new DeskRecord.Input("Library entrance counter","Public counter","Public counter","Confirmed","REFILL-19",LocalDate.now().plusDays(10),"Library reception confirmed six days and a clear route from the street.",6));
  repo.insert("4",new DeskRecord.Input("Market café seasonal hours","Outreach team","Café","Invited","REFILL-21",LocalDate.now().plusDays(14),"Check whether Saturday hours change in the winter.",5));
  repo.insert("5",new DeskRecord.Input("North neighbourhood venue","Neighbourhood desk","Community venue","Checking","REFILL-22",LocalDate.now().plusDays(18),"Confirm the sign and public entrance after the reception move.",3));
  repo.insert("6",new DeskRecord.Input("Reception bottle refill","Public counter","Public counter","Confirmed","REFILL-23",LocalDate.now().plusDays(22),"Reception confirmed the weekday schedule and marked the refill point.",6));
  }};
 }
}
