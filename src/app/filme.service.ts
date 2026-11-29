import { HttpClient, HttpParams } from "@angular/common/http";
import { Injectable, inject } from "@angular/core";
import { Observable } from "rxjs";
import { FilmeSugerido, PageResponse } from "./filme.model";

@Injectable({
    providedIn: "root"
})
export class FilmeService {
    private http = inject(HttpClient);
    private apiUrl = "http://localhost:8080/api/filmes";

    listarFilmes(
        nome?: string,
        page = 0,
        size = 20,
        sortBy = "id",
        direction = "asc"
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
