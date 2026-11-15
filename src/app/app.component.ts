import { CommonModule } from "@angular/common";
import { ChangeDetectorRef, Component, OnInit } from "@angular/core";
import { FilmeSugerido } from "./filme.model";
import { FilmeService } from "./filme.service";
import { FormsModule } from "@angular/forms";

@Component({
	selector: "app-root",
	standalone: true,
	imports: [CommonModule, FormsModule],
	templateUrl: "./app.component.html",
	styleUrls: ["./app.component.css"],
})
export class AppComponent implements OnInit {
	title = "Filmoteca TheBobo's";

	menuItems = [
		{ name: 'Início', icon: '🏠', active: true },
		{ name: 'Meus Filmes', icon: '🎬', active: false },
		{ name: 'Sorteador', icon: '🎲', active: false },
		{ name: 'Grupos', icon: '👥', active: false },
	];

	filmes: FilmeSugerido[] = [];
	carregando: boolean = true;
	erroConexao: string | null = null;

	filtroNome: string = '';
	paginaAtual: number = 0;
	tamanhoPagina: number = 20;
	totalPaginas: number = 0;
	totalElementos: number = 0;
	sortBy: string = 'id';
	direction: string = 'asc';

	opcoesTamanhoPagina: number[] = [5, 20, 50, 100];

	constructor(
		private filmeService: FilmeService,
		private cdr: ChangeDetectorRef
	) {}

	ngOnInit(): void {
		this.carregarFilmes();
	}

	carregarFilmes(): void {
		this.carregando = true;
		this.erroConexao = null;

		this.filmeService.listarFilmes(
			this.filtroNome,
			this.paginaAtual,
			this.tamanhoPagina,
			this.sortBy,
			this.direction
		).subscribe({
			next: (resposta) => {
				this.filmes = resposta.content;
				this.totalPaginas = resposta.totalPages;
				this.totalElementos = resposta.totalElements;
				this.paginaAtual = resposta.number;
				this.carregando = false;
				this.cdr.detectChanges();
			},
			error: (erro) => {
				console.error("Erro ao buscar filmes:", erro);
				this.erroConexao = "Não foi possível conectar ao servidor ou carregar os filmes.";
				this.carregando = false;
				this.cdr.detectChanges();
			}
		});
	}

	// Ações da interface
	aplicarFiltro(): void {
		this.paginaAtual = 0;
		this.carregarFilmes();
	}

	mudarOrdenacao(campo: string): void {
		if (this.sortBy === campo) {
			this.direction = this.direction === 'asc' ? 'desc' : 'asc';
		} else {
			this.sortBy = campo;
			this.direction = 'asc';
		}

		this.carregarFilmes();
	}

	mudarTamanhoPagina(event: any): void {
		this.tamanhoPagina = Number(event.target.value);
		this.paginaAtual = 0;
		this.carregarFilmes();
	}

	proximaPagina(): void {
		if (this.paginaAtual < this.totalPaginas - 1) {
			this.paginaAtual++;
			this.carregarFilmes();
		}
	}

	paginaAnterior(): void {
		if (this.paginaAtual > 0) {
			this.paginaAtual--;
			this.carregarFilmes();
		}
	}
}
