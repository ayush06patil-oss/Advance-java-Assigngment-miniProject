$(function(){
  $('.validate-form').on('submit',function(e){
    let form=this;
    if(!form.checkValidity()){e.preventDefault();form.reportValidity();}
  });
  $('.confirm-delete').on('submit',function(){return confirm('Delete this course? Courses with existing registrations cannot be deleted.');});
});
