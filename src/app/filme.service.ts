import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { FilmeSugerido } from "./filme.model";

@Injectable({
    providedIn: "root"
})
export class FilmeService {
    private apiUrl = "http://localhost:8080/api/filmes";

    constructor(private http: HttpClient) {}

    listarFilmes(): Observable<FilmeSugerido[]> {
        return this.http.get<FilmeSugerido[]>(this.apiUrl);
    }
}
