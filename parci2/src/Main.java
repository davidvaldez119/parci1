import java.util.Calendar;
import java.util.*;
import java.util.GregorianCalendar;

public class Main {
  public static void main(String[] args) {

    System.out.printf("esto anda ...!!");
    Date fecha = new GregorianCalendar(2025, Calendar.JUNE, 24).getTime();

    Evento e1 = new Evento("la birra bar", "la bifurcada", "22:00", "jaime cienfuego", true, 25000.00, 200, fecha,
        Tipo.DEPORTE);

    Evento e2 = new Evento("teatro colimeo", "la tipica", "24:00", "el rosarino", true, 15000.00, 100, fecha,
        Tipo.LITERATURA);

    Evento e3 = new Evento("caledonia espacio", "la trememunda", "22:00", "jaime cienfuego", false, 0.00, 50, fecha,
        Tipo.CINE);

    ManejaEvento gestorEvento = new ManejaEvento();

    try {
      gestorEvento.carga1Evento(e1);// los cargo con un try catch porque si hay un error no carga el resto
      gestorEvento.carga1Evento(e2);
      gestorEvento.carga1Evento(e3);

    } catch (ExcepcionCampoFaltante e) {
      System.out.println(e.getMessage());
    }

    Patrocinadores p1 = new Patrocinadores("jose de ser", "josedeSer@quelopario.com", "humo");
    Asistente a1 = new Asistente("lolo canuto", "canutoChapi@hotmail");
    Expositores ex1 = new Expositores("lulu la locotona", "luluVilla@hotmail.com", "animacionde eventos de mayores");
    GestorDeAsitentes gestorAsistente = new GestorDeAsitentes();

    gestorAsistente.ingresa1Asistente(p1);
  }
}
