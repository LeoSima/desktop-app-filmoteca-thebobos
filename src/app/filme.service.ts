import { HttpClient, HttpParams } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { FilmeSugerido, PageResponse } from "./filme.model";

@Injectable({
    providedIn: "root"
})
export class FilmeService {
    private apiUrl = "http://localhost:8080/api/filmes";

    constructor(private http: HttpClient) {}

    listarFilmes(
        nome?: string,
        page: number = 0,
        size: number = 20,
        sortBy: string = "id",
        direction: string = "asc"
    ): Observable<PageResponse<FilmeSugerido>> {
        let params = new HttpParams()
            .set("page", page.toString())
            .set("size", size.toString())
            .set("sortBy", sortBy)
            .set("direction", direction);

        if (nome && nome.trim() !== "") {
            params = params.set("nome", nome.trim());
        }

        return this.http.get<PageResponse<FilmeSugerido>>(this.apiUrl, { params });
    }
}
