import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ConfirmAddEditComponent } from './confirm-add-edit.component';

describe('ConfirmAddEditComponent', () => {
  let component: ConfirmAddEditComponent;
  let fixture: ComponentFixture<ConfirmAddEditComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ConfirmAddEditComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ConfirmAddEditComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
