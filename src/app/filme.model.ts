export interface FilmeSugerido {
	id: number;
	nomeFilme: string;
	discordUserId: string;
	discordUserName: string;
	dataSugestao: string;
};

export interface PageResponse<T> {
	content: T[];
	totalPages: number;
	totalElements: number;
	size: number;
	number: number;
	first: boolean;
	last: boolean;
}
