select m.name as member_name, m.address, loan.*, book.*, author.*
from member m
inner join loan
using (member_id)
inner join book
using (book_id)
inner join author using(author_id);