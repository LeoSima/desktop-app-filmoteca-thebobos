import { CommonModule } from "@angular/common";
import { Component } from "@angular/core";

@Component({
	selector: "app-root",
	standalone: true,
	imports: [CommonModule],
	templateUrl: "./app.component.html",
	styleUrls: ["./app.component.css"],
})
export class AppComponent {
	title = "Filmoteca TheBobo's";

	menuItems = [
		{ name: 'Início', icon: '🏠', active: true },
		{ name: 'Meus Filmes', icon: '🎬', active: false },
		{ name: 'Sorteador', icon: '🎲', active: false },
		{ name: 'Grupos', icon: '👥', active: false },
	];
}
