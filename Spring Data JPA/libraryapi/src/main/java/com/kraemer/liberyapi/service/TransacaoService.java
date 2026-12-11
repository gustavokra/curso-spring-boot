package com.kraemer.liberyapi.service;

import com.kraemer.liberyapi.model.Autor;
import com.kraemer.liberyapi.model.GeneroLivro;
import com.kraemer.liberyapi.model.Livro;
import com.kraemer.liberyapi.repository.AutorRepository;
import com.kraemer.liberyapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class TransacaoService {

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;


    // livro (titulo, ...,,
    @Transactional
    public void salvarLivroComFoto() {
        // salva o livro
        //repository.save(livro)

        // pega id do livro = livro.getId();
        // var id = livro.getId();

        // salvar foto do livro -> bucket na nuvem
        // bucketService.salvar(livro.getFoto, id + ".png")

        // atualizar nome arquivo que foi salvo
        // livro.setNomeArquivoFoto(id + ".png);

    }

    @Transactional
    public void atualizacaoSemAtualizar() {
        var livro = livroRepository
                .findById(UUID.fromString("51c1f715-87df-4349-bcb2-861321c8dc07"))
                .orElse(null);

        livro.setDataPublicacao(LocalDate.of(2024, 6, 1));
    }

    @Transactional
    public void executar() {
        // Salva o autor
        Autor autor = new Autor();

        autor.setNome("Teste Francisco");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1951, 1, 31));

        autorRepository.saveAndFlush(autor);

        // Salva o livro
        Livro livro = new Livro();
        livro.setIsbn("009012-0129192");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("Teste Livro do Francisco");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));

        livro.setAutor(autor);

        livroRepository.saveAndFlush(livro);

        if(autor.getNome().equals("Teste Francisco")) {
            throw new RuntimeException("Rollback");
        }
    }
}


