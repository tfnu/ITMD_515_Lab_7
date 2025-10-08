<%-- 
    Document   : film.jsp
    Created on : Feb 6, 2023, 7:55:47 PM
    Author     : Tripti FNU (A20503656)
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>New Film Page</title>
    </head>
    <body>
        <h1>Create a New Film</h1>
  
        <form method="post" action="/tfnu-fp/film">
            <div>
                <label>Film Id</label>
                <input type="text" id="filmId" name="filmId" value="${requestScope.film.filmId}"/>
            </div>
            <div>
                <label>Title</label>
                <input type="text" id="title" name="title" value="${requestScope.film.title}"/>
            </div>
            <div>
                <label>Language Id</label>
                <input type="text" id="languageId" name="languageId" value="${requestScope.film.languageId}"/>
            </div>
            <div>
                <label>Rental Duration</label>
                <select id="rentalDuration" name="rentalDuration"/>
                <option value="3" ${requestScope.film.rentalDuration eq 3? 'selected':''}>3</option>
                <option value="4" ${requestScope.film.rentalDuration eq 4? 'selected':''}>4</option>
                <option value="5" ${requestScope.film.rentalDuration eq 5? 'selected':''}>5</option>
                <option value="6" ${requestScope.film.rentalDuration eq 6? 'selected':''}>6</option>
                <option value="7" ${requestScope.film.rentalDuration eq 7? 'selected':''}>7</option>
                </select>
            </div>
            <div>
                <label>Rental Rate</label>
                <input type="text" id="rentalRate" name="rentalRate" value="${requestScope.film.rentalRate}"/>
            </div>
            <div>
                <label>Replacement Cost</label>
                <input type="text" id="replacementCost" name="replacementCost" value="${requestScope.film.replacementCost}"/>
            </div>
            <div>
                <label>Last Update</label>
                <input type="date" id="lastUpdate" name="lastUpdate" value="${requestScope.film.lastUpdate}"/>
            </div>
            <div>
                <label>Description</label>
                <input type="text" id="description" name="description" value="${requestScope.film.description}"/>
            </div>
            <button type="submit">Create</button>
        </form>
    </body>
</html>
