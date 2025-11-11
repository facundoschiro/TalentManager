import { Injectable } from '@angular/core';
import { HttpClient, HttpEvent, HttpEventType, HttpRequest } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { environment } from '../../environments/environment';
@Injectable({ providedIn: 'root' })
export class CsvUploadService {
  private readonly url = `${environment.baseUrl}/api/event-acces/upload-csv`;

  constructor(private http: HttpClient) {}

  upload(file: File): Observable<{ progress?: number; result?: any }> {
    const form = new FormData();
    form.append('file', file, file.name);

    const req = new HttpRequest('POST', this.url, form, { reportProgress: true });
    return this.http.request(req).pipe(
      map((event: HttpEvent<any>) => {
        switch (event.type) {
          case HttpEventType.Sent:
            return { progress: 0 };
          case HttpEventType.UploadProgress:
            return { progress: event.total ? Math.round(100 * event.loaded / event.total) : 0 };
          case HttpEventType.Response:
            return { progress: 100, result: event.body };
          default:
            return {};
        }
      })
    );
  }
}
