package projetos.springboot.projeto_noc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import projetos.springboot.projeto_noc.model.UsuarioModel;
import projetos.springboot.projeto_noc.repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	@Autowired
	private UsuarioRepository usuarioRepository;//criei para testar minha persistência
	
	public List<UsuarioModel> listarUsuarios(){
		  
		List<UsuarioModel> listaUsuarios = usuarioRepository.findAll();//executa e consulta no banco de dados
		//1: O método findAll() é chamado.
    	//2: O Spring Data JPA gera queries SQL automaticamente. - Spring Data JPA(Java Persistense API) forcene interfaces e métodos prontos para realizar operaçõse com o banco de dados 
    	//3: O banco retorna os registros.
    	//4: Cada registro é convertido em um objeto UsuarioModel.
    	//5: A lista de objetos é atribuída à variável usuarios.
		
		return listaUsuarios;
	}
	
	public UsuarioModel salvarUsuarios(UsuarioModel usuarioModel) {
		
		UsuarioModel usuario = usuarioRepository.save(usuarioModel);//salva meus dados no banco
		
		return usuario;
		
	}
	
	public void deletarUsuario(Long id) {
		
		if (!usuarioRepository.existsById(id)) {
			throw new RuntimeException("Usuário com ID " + id + " não existe.");
		}
		
		usuarioRepository.deleteById(id);//deleta meu usuário no banco, através do ID
		
	}
	
	public UsuarioModel buscarUsuarioPeloId(Long id) {
		
		try {
			UsuarioModel usuarioModel = usuarioRepository.findById(id).get();
			return usuarioModel;
		}catch(RuntimeException e) {
			 throw new RuntimeException("Usuário com ID " + id + " não existe.");
		}	
				
	}
	
	public List<UsuarioModel> buscarUsuarioPeloNome(String nome){
		
		List<UsuarioModel> usuarioModel = usuarioRepository.buscarPorNome(nome.trim().toUpperCase());//busca usuário pelo nome - trim() retira o espaço
		
		return usuarioModel;
	}
	
	public UsuarioModel atualizarUsuario(UsuarioModel usuarioModel) {
		
		if(usuarioModel.getId() == null) {//verificando se o ID está nulo ou não
			   throw new IllegalArgumentException("O id não foi informado!");
		}
		
		if (!usuarioRepository.existsById(usuarioModel.getId())) {//verifica se o usuário não existe no banco de dados - isto se dá porque este endpoint deve atualizar dados de usuários existentes, e não salvar novos usuários
			throw new RuntimeException("Usuário com ID " + usuarioModel.getId() + " não existe.");
	    }
		
		return usuarioRepository.saveAndFlush(usuarioModel);
	}

}
