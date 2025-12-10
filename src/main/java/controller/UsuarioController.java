package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import model.Usuario;
import service.UsuarioService;
import to.input.UsuarioTOInput;
import to.output.UsuarioTOoutput;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@RestController
@RequestMapping(value = "/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
@Api(value = "/usuarios", tags = { "Usuarios - UsuarioController" })
public class UsuarioController {
    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    @ApiOperation(value = "Salvar registro", notes = "Salva um novo registro no banco de dados")
    public ResponseEntity<UsuarioTOoutput> save(@RequestBody UsuarioTOInput input) {
        final var editora = input;

        final Usuario created = usuarioService.save(editora.build());

        return new ResponseEntity<>(new UsuarioTOoutput(created),
                HttpStatus.CREATED);
    }

    @PutMapping
    @ApiOperation(value = "Atualizar registro", notes = "Atualiza um registro existente no banco de dados")
    public ResponseEntity<UsuarioTOoutput> edit(@RequestBody UsuarioTOInput input) {

        final Usuario created = usuarioService.save(input.build());

        return new ResponseEntity<>(new UsuarioTOoutput(created), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    @ApiOperation(value = "Pesquisar por ID", notes = "Retorna o registro de acordo com o ID repassado")
    public ResponseEntity<UsuarioTOoutput> findById(@PathVariable("id") Integer id) {

        return ResponseEntity.ok(usuarioService.findById(id).map(UsuarioTOoutput::new).orElse(null));
    }

    @GetMapping
    @ApiOperation(value = "Listar todos", notes = "Retorna todos os registros")
    public ResponseEntity<List<UsuarioTOoutput>> findAll() {

        return ResponseEntity.ok(usuarioService.findAll().stream().map(UsuarioTOoutput::new).toList());
    }

    @DeleteExchange("/{id}")
    @ApiOperation(value = "Deletar por ID", notes = "Remove o registro de acordo com o ID repassado")
    public ResponseEntity<Void> deleteById(@PathVariable("id") Integer id) {

        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/pegarPorEmail")
    @ApiOperation(value = "Pesquisar por ID", notes = "Retorna o registro de acordo com o ID repassado")
    public ResponseEntity<UsuarioTOoutput> findByEmail(
            @RequestParam(required = false) String email) {
        return ResponseEntity.ok(usuarioService.findByEmail(email).map(UsuarioTOoutput::new).orElse(null));
    }
}
