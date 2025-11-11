import { Component, OnInit } from '@angular/core';
import { CsvUploadService } from '../../services/csv-upload.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent implements OnInit {

  selectedFile: File | null = null;
  fileName: string | null = null;

  uploading = false;
  progress: number | null = null;

  successMsg: string | null = null;
  errorMsg: string | null = null;

  constructor(private csvSrv: CsvUploadService) {}

  ngOnInit() {}

  openPicker(input: HTMLInputElement) {
    this.successMsg = null;
    this.errorMsg = null;
    input.click();
  }

  onFileSelected(evt: Event) {
    const input = evt.target as HTMLInputElement;
    if (!input.files || input.files.length === 0) { return; }

    this.selectedFile = input.files[0];
    this.fileName = this.selectedFile.name;

    this.upload();
    input.value = '';
  }

  upload() {
    if (!this.selectedFile || this.uploading) { return; }
    this.uploading = true;
    this.progress = 0;
    this.successMsg = null;
    this.errorMsg = null;

    this.csvSrv.upload(this.selectedFile).subscribe({
      next: (e: any) => {
        if (typeof e.progress === 'number') {
          this.progress = e.progress;
        }
        if (e.result) {
          var rows = (e.result && e.result.rowsInTable != null) ? e.result.rowsInTable : '-';
          this.successMsg = 'Importación OK. Filas en tabla: ' + rows;
        }
      },
      error: (err: any) => {
        var msg = (err && err.error && err.error.error) ? err.error.error : 'Error subiendo el CSV';
        this.errorMsg = msg;
        this.uploading = false;
        this.progress = null;
      },
      complete: () => {
        this.uploading = false;
      }
    });

  }
}
