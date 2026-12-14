package br.edu.iftm.livraria.controller;

import br.edu.iftm.livraria.model.Livro;
import br.edu.iftm.livraria.service.LivroService;
import br.edu.iftm.livraria.service.RegraNegocioException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/livros")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(@RequestParam(name = "q", required = false) String q, Model model) {
        model.addAttribute("livros", service.listar(q));
        model.addAttribute("q", q);
        return "livros/lista";
    }

    @GetMapping("/{id}")
    public String detalhar(@PathVariable Long id, Model model) {
        model.addAttribute("livro", service.buscarPorId(id));
        return "livros/detalhe";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("livro", new Livro());
        return "livros/form";
    }

    @PostMapping
    public String criar(@Valid @ModelAttribute("livro") Livro livro,
                        BindingResult result,
                        RedirectAttributes redirect) {
        return salvar(livro, result, redirect, "Livro cadastrado com sucesso.");
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("livro", service.buscarPorId(id));
        return "livros/form";
    }

    @PostMapping("/{id}")
    public String atualizar(@PathVariable Long id,
                            @Valid @ModelAttribute("livro") Livro livro,
                            BindingResult result,
                            RedirectAttributes redirect) {
        livro.setId(id);
        return salvar(livro, result, redirect, "Livro atualizado com sucesso.");
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        service.excluir(id);
        redirect.addFlashAttribute("mensagem", "Livro excluído com sucesso.");
        return "redirect:/livros";
    }

    private String salvar(Livro livro, BindingResult result,
                          RedirectAttributes redirect, String mensagem) {
        if (result.hasErrors()) {
            return "livros/form";
        }
        try {
            service.salvar(livro);
        } catch (RegraNegocioException e) {
            result.rejectValue("isbn", "isbn.duplicado", e.getMessage());
            return "livros/form";
        }
        redirect.addFlashAttribute("mensagem", mensagem);
        return "redirect:/livros";
    }
}
