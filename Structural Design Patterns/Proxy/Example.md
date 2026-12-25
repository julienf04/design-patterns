### Example description:

You're designing an app that has a Product service. This service
provides some functionality. One of the functionalities is to get
all the products.
You want to log when someone request the products
to gain more traceability/observability, so your system is "better"
according to the ISO 25010 standard.

But your product shouldn't do that, as it would violate the
Single Responsibility principle of the SOLID principles,
since it would then be responsible for managing the products
and logging.

So a good way to solve it is by using the Proxy design pattern, so
you can log in the proxy and delegates the request to the real
Product service.