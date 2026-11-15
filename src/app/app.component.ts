import { CommonModule } from "@angular/common";
import { ChangeDetectorRef, Component, OnInit } from "@angular/core";
import { FilmeSugerido } from "./filme.model";
import { FilmeService } from "./filme.service";

@Component({
	selector: "app-root",
	standalone: true,
	imports: [CommonModule],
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

		this.filmeService.listarFilmes().subscribe({
			next: (dados) => {
				this.filmes = dados;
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
}
