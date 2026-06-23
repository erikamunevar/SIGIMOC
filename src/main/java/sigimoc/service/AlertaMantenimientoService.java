package sigimoc.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import sigimoc.entity.Mantenimiento;

@Service
public class AlertaMantenimientoService {

    private final MantenimientoService mantenimientoService;

    public AlertaMantenimientoService(
            MantenimientoService mantenimientoService) {

        this.mantenimientoService = mantenimientoService;
    }

    @Scheduled(cron = "0 0 8 * * ?")
    public void revisarMantenimientos() {

        System.out.println("Revisando mantenimientos...");

        for (Mantenimiento m : mantenimientoService.listar()) {

            long dias = ChronoUnit.DAYS.between(
                    LocalDate.now(),
                    m.getFechaProgramada());

            if (dias == 12 ||
                dias == 7 ||
                dias == 5 ||
                dias == 1) {

                System.out.println(
                    "ALERTA: El mantenimiento "
                    + m.getId()
                    + " vence en "
                    + dias
                    + " días");
            }
        }
    }
}