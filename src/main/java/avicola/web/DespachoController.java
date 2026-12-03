package avicola.web;

import avicola.excepciones.*;
import avicola.modelo.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DespachoController {

    private final Inventario inventario;
    private final GestorDespacho gestor;
    private final List<Cliente> clientes;

    public DespachoController() {
        this.inventario = new Inventario();
        this.inventario.establecerStock(Calibre.PRIMERA, 120);
        this.inventario.establecerStock(Calibre.EXTRA, 80);
        this.inventario.establecerStock(Calibre.SUPER, 40);

        this.gestor = new GestorDespacho(inventario);

        this.clientes = new ArrayList<>();
        this.clientes.add(new Cliente("1", "Distribuidora Norte", 5000000, 1000000, 10, 40));
        this.clientes.add(new Cliente("2", "Comercial Sur", 2000000, 1900000, 5, 20));
        this.clientes.add(new Cliente("3", "Supermercado Central", 8000000, 2500000, 15, 60));
    }

    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("inventario", inventario);
        model.addAttribute("calibres", Calibre.values());
        model.addAttribute("clientes", clientes);
        return "listar";
    }

    @GetMapping("/operar")
    public String mostrarOperar(Model model) {
        model.addAttribute("calibres", Calibre.values());
        model.addAttribute("clientes", clientes);
        return "operar";
    }

    @PostMapping("/despachar")
    public String procesarDespacho(
            @RequestParam String tipoVenta,
            @RequestParam String calibreStr,
            @RequestParam int cantidad,
            @RequestParam(required = false) String clienteId,
            RedirectAttributes redirect) {
        try {
            Calibre calibre = Calibre.valueOf(calibreStr);
            Venta venta;

            if ("MAYORISTA".equals(tipoVenta)) {
                Cliente cliente = clientes.stream()
                        .filter(c -> c.getId().equals(clienteId))
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Debe seleccionar un cliente válido."));
                venta = new VentaMayorista(cliente, calibre, cantidad);
            } else {
                venta = new VentaDetalle(calibre, cantidad);
            }

            gestor.procesarVenta(venta);
            redirect.addFlashAttribute("exito", "Despacho registrado correctamente por un monto de $" + String.format("%,.0f", venta.calcularTotal()));
        } catch (StockCalibreInsuficienteException | CreditoExcedidoException e) {
            redirect.addFlashAttribute("error", "RECHAZADO: " + e.getMessage());
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "ERROR: " + e.getMessage());
        }
        return "redirect:/operar";
    }

    @PostMapping("/devolver")
    public String procesarDevolucion(
            @RequestParam String clienteId,
            @RequestParam int cajas,
            RedirectAttributes redirect) {
        try {
            Cliente cliente = clientes.stream()
                    .filter(c -> c.getId().equals(clienteId))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));
            
            gestor.registrarDevolucion(cliente, cajas);
            redirect.addFlashAttribute("exito", "Devolución de " + cajas + " cajas registrada a " + cliente.getNombre());
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "ERROR EN DEVOLUCIÓN: " + e.getMessage());
        }
        return "redirect:/operar";
    }

    @GetMapping("/reporte")
    public String verReporte(Model model) {
        int totalCajasPrestadas = clientes.stream().mapToInt(Cliente::getCajasPrestadas).sum();
        double totalDeudaMayorista = clientes.stream().mapToDouble(Cliente::getSaldoPendiente).sum();

        model.addAttribute("clientes", clientes);
        model.addAttribute("totalCajasPrestadas", totalCajasPrestadas);
        model.addAttribute("totalDeudaMayorista", totalDeudaMayorista);
        return "reporte";
    }
}
