
# GraphQL Query Examples

## Variables
query CustomerByID($id: ID!) {
  customer(id: $id) {
    id
    name
    email
  }
}

## Without Variables
query {
  customer(id: "1") {
    id
    name
    email
  }
}
## Using Fragments
query {
  customer(id: "1") {
    ...CustomerDetails
  }
}
## Using Fragments with Variables
query CustomerByID($id: ID!) {
  customer(id: $id) {
    ...CustomerDetails
  }
}

## Fragment Definition
fragment CustomerDetails on Customer {
  id
  name
  email
}
  orders {
    id
    total
    items {
      product {
        name
        price
      }
      quantity
    }
  }
}

## Nested Queries
query {
  customer(id: "1") {
    id
    name
    email
    orders {
      id
      total
      items {
        product {
          name
          price
        }
        quantity
      }
    }
  }
}

## Aliases
query {
  firstCustomer: customer(id: "1") {
    id
    name
    email
  }
  secondCustomer: customer(id: "2") {
    id
    name
    email
  }
}

## Directives

### include directive example
query CustomerByID($id: ID!, $includeEmail: Boolean!) {
  customer(id: $id) {
    id
    name
    email @include(if: $includeEmail)
  }
}

### skip directive example
query CustomerByID($id: ID!, $skipEmail: Boolean!) {
  customer(id: $id) {
    id
    name
    email @skip(if: $skipEmail)
  }
}

### deprecated directive example
query {
  customer(id: "1") {
    id
    name
    oldField @deprecated(reason: "Use 'newField' instead")
    newField
  }
}




