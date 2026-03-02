import { TestBed } from '@angular/core/testing';

import { CertificationListService } from './certification-list.service';

describe('CertificationListService', () => {
  let service: CertificationListService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CertificationListService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
