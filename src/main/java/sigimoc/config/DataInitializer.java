package sigimoc.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sigimoc.entity.Activo;
import sigimoc.entity.Costo;
import sigimoc.entity.Mantenimiento;
import sigimoc.repository.ActivoRepository;
import sigimoc.repository.CostoRepository;
import sigimoc.repository.MantenimientoRepository;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ActivoRepository activoRepo;
    private final CostoRepository costoRepo;
    private final MantenimientoRepository mantRepo;

    public DataInitializer(ActivoRepository activoRepo, CostoRepository costoRepo, MantenimientoRepository mantRepo) {
        this.activoRepo = activoRepo;
        this.costoRepo = costoRepo;
        this.mantRepo = mantRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (activoRepo.count() == 0) {
            Activo a1 = new Activo(); a1.setCodigo("ACT0001"); a1.setNombre("Servidor Producción"); a1.setTipo("Servidor"); a1.setMarca("Dell"); a1.setEstado("Activo"); a1.setUbicacion("Medellín"); a1.setCategoria("Infraestructura");
            Activo a2 = new Activo(); a2.setCodigo("ACT0002"); a2.setNombre("VM Jenkins"); a2.setTipo("VM"); a2.setMarca("VMware"); a2.setEstado("Activo"); a2.setUbicacion("Cali"); a2.setCategoria("Cloud");
            Activo a3 = new Activo(); a3.setCodigo("ACT0003"); a3.setNombre("Firewall Principal"); a3.setTipo("Firewall"); a3.setMarca("Cisco"); a3.setEstado("Activo"); a3.setUbicacion("Bogotá"); a3.setCategoria("Seguridad");
            Activo a4 = new Activo(); a4.setCodigo("ACT0004"); a4.setNombre("Laptop Soporte"); a4.setTipo("Laptop"); a4.setMarca("Lenovo"); a4.setEstado("Activo"); a4.setUbicacion("Medellín"); a4.setCategoria("Endpoint");
            Activo a5 = new Activo(); a5.setCodigo("ACT0005"); a5.setNombre("Storage NAS"); a5.setTipo("Storage"); a5.setMarca("Synology"); a5.setEstado("Activo"); a5.setUbicacion("Bogotá"); a5.setCategoria("Infraestructura");
            Activo a6 = new Activo(); a6.setCodigo("ACT0006"); a6.setNombre("Estación Diseño"); a6.setTipo("PC"); a6.setMarca("HP"); a6.setEstado("Activo"); a6.setUbicacion("Cali"); a6.setCategoria("Endpoint");
            activoRepo.save(a1); activoRepo.save(a2); activoRepo.save(a3); activoRepo.save(a4); activoRepo.save(a5); activoRepo.save(a6);
        }

        if (costoRepo.count() == 0) {
            Costo c1 = new Costo(); c1.setRecurso("Servidor Producción"); c1.setCategoria("Infraestructura"); c1.setCostoMensual(1500000.0); c1.setCostoAnual(18000000.0);
            Costo c2 = new Costo(); c2.setRecurso("VM Jenkins"); c2.setCategoria("Cloud"); c2.setCostoMensual(300000.0); c2.setCostoAnual(3600000.0);
            Costo c3 = new Costo(); c3.setRecurso("Firewall Principal"); c3.setCategoria("Seguridad"); c3.setCostoMensual(500000.0); c3.setCostoAnual(6000000.0);
            Costo c4 = new Costo(); c4.setRecurso("Licencias Office"); c4.setCategoria("Licenciamiento"); c4.setCostoMensual(700000.0); c4.setCostoAnual(8400000.0);
            Costo c5 = new Costo(); c5.setRecurso("Storage NAS"); c5.setCategoria("Infraestructura"); c5.setCostoMensual(400000.0); c5.setCostoAnual(4800000.0);
            // costs from previous years (simulated as historical entries) saved as separate rows
            Costo c6 = new Costo(); c6.setRecurso("Licencias Office (2023)"); c6.setCategoria("Licenciamiento"); c6.setCostoMensual(600000.0); c6.setCostoAnual(7200000.0);
            costoRepo.save(c1); costoRepo.save(c2); costoRepo.save(c3); costoRepo.save(c4); costoRepo.save(c5); costoRepo.save(c6);
        }

        if (mantRepo.count() == 0) {
            // assign to activos
            Activo a1 = activoRepo.findAll().get(0);
            Activo a2 = activoRepo.findAll().get(1);
            Mantenimiento m1 = new Mantenimiento(); m1.setTipo("Preventivo"); m1.setEstado("Pendiente"); m1.setFechaProgramada(LocalDate.now().plusDays(7)); m1.setActivo(a1); m1.setContactoTelefono("3144884996");
            Mantenimiento m2 = new Mantenimiento(); m2.setTipo("Correctivo"); m2.setEstado("En Proceso"); m2.setFechaProgramada(LocalDate.now().plusDays(1)); m2.setActivo(a2); m2.setContactoTelefono("3144884996");
            Mantenimiento m3 = new Mantenimiento(); m3.setTipo("Actualización"); m3.setEstado("Finalizado"); m3.setFechaProgramada(LocalDate.now().minusDays(10)); m3.setActivo(a1); m3.setContactoTelefono("3144884996");
            Mantenimiento m4 = new Mantenimiento(); m4.setTipo("Cambio de Disco"); m4.setEstado("Pendiente"); m4.setFechaProgramada(LocalDate.now().plusDays(30)); m4.setActivo(a2); m4.setContactoTelefono("3144884996");
            mantRepo.save(m1); mantRepo.save(m2); mantRepo.save(m3); mantRepo.save(m4);
        }
    }
}
